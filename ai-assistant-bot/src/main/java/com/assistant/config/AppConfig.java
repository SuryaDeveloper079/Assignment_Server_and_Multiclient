package com.assistant.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {
    private static AppConfig instance;
    private Properties properties;

    private AppConfig() {
        properties = new Properties();
        loadConfig();
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    private void loadConfig() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            } else {
                loadDefaultConfig();
            }
        } catch (IOException e) {
            System.err.println("Error loading configuration: " + e.getMessage());
            loadDefaultConfig();
        }
    }

    private void loadDefaultConfig() {
        properties.setProperty("ai.api.url", "https://api.openai.com/v1/chat/completions");
        properties.setProperty("ai.model", "gpt-3.5-turbo");
        properties.setProperty("ai.temperature", "0.7");
        properties.setProperty("ai.max.tokens", "1000");
        properties.setProperty("bot.name", "Assistant");
        properties.setProperty("bot.prefix", ">");
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public String getApiUrl() {
        return getProperty("ai.api.url");
    }

    public String getApiKey() {
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey == null) {
            apiKey = getProperty("ai.api.key", "");
        }
        return apiKey;
    }

    public String getModel() {
        return getProperty("ai.model");
    }

    public double getTemperature() {
        return Double.parseDouble(getProperty("ai.temperature", "0.7"));
    }

    public int getMaxTokens() {
        return Integer.parseInt(getProperty("ai.max.tokens", "1000"));
    }

    public String getBotName() {
        return getProperty("bot.name");
    }

    public String getBotPrefix() {
        return getProperty("bot.prefix");
    }
}
