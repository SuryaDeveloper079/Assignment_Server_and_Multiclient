package com.assistant.service;

import com.assistant.config.AppConfig;
import com.assistant.model.AIRequest;
import com.assistant.model.AIResponse;
import com.google.gson.Gson;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AIService {
    private static final Logger logger = LoggerFactory.getLogger(AIService.class);
    private final OkHttpClient client;
    private final Gson gson;
    private final AppConfig config;
    private final List<AIRequest.MessagePayload> conversationHistory;

    public AIService() {
        this.config = AppConfig.getInstance();
        this.client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();
        this.gson = new Gson();
        this.conversationHistory = new ArrayList<>();
    }

    public String sendMessage(String userMessage) {
        try {
            conversationHistory.add(new AIRequest.MessagePayload("user", userMessage));

            AIRequest request = new AIRequest(
                    config.getModel(),
                    new ArrayList<>(conversationHistory),
                    config.getTemperature(),
                    config.getMaxTokens()
            );

            String jsonRequest = gson.toJson(request);
            logger.debug("Sending request to AI service: {}", jsonRequest);

            RequestBody body = RequestBody.create(
                    jsonRequest,
                    MediaType.parse("application/json")
            );

            String apiKey = config.getApiKey();
            if (apiKey == null || apiKey.isEmpty()) {
                return "Error: API key not configured. Please set OPENAI_API_KEY environment variable or configure it in config.properties";
            }

            Request httpRequest = new Request.Builder()
                    .url(config.getApiUrl())
                    .addHeader("Content-Type", "application/json")
                    .addHeader("Authorization", "Bearer " + apiKey)
                    .post(body)
                    .build();

            try (Response response = client.newCall(httpRequest).execute()) {
                if (!response.isSuccessful()) {
                    logger.error("API request failed with code: {}", response.code());
                    return "Error: API request failed with code " + response.code();
                }

                String responseBody = response.body().string();
                logger.debug("Received response: {}", responseBody);

                AIResponse aiResponse = gson.fromJson(responseBody, AIResponse.class);
                String assistantMessage = aiResponse.getChoices().get(0).getMessage().getContent();

                conversationHistory.add(new AIRequest.MessagePayload("assistant", assistantMessage));

                return assistantMessage;
            }
        } catch (IOException e) {
            logger.error("Error communicating with AI service", e);
            return "Error: Failed to communicate with AI service - " + e.getMessage();
        }
    }

    public void clearHistory() {
        conversationHistory.clear();
        logger.info("Conversation history cleared");
    }

    public int getHistorySize() {
        return conversationHistory.size();
    }

    public List<AIRequest.MessagePayload> getHistory() {
        return new ArrayList<>(conversationHistory);
    }
}
