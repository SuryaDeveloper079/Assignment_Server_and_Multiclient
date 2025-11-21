package com.assistant.model;

import java.util.List;

public class AIRequest {
    private String model;
    private List<MessagePayload> messages;
    private double temperature;
    private int maxTokens;

    public AIRequest(String model, List<MessagePayload> messages, double temperature, int maxTokens) {
        this.model = model;
        this.messages = messages;
        this.temperature = temperature;
        this.maxTokens = maxTokens;
    }

    public String getModel() {
        return model;
    }

    public List<MessagePayload> getMessages() {
        return messages;
    }

    public double getTemperature() {
        return temperature;
    }

    public int getMaxTokens() {
        return maxTokens;
    }

    public static class MessagePayload {
        private String role;
        private String content;

        public MessagePayload(String role, String content) {
            this.role = role;
            this.content = content;
        }

        public String getRole() {
            return role;
        }

        public String getContent() {
            return content;
        }
    }
}
