package com.assistant.model;

import java.util.List;

public class AIResponse {
    private String id;
    private String object;
    private long created;
    private String model;
    private List<Choice> choices;

    public String getId() {
        return id;
    }

    public List<Choice> getChoices() {
        return choices;
    }

    public static class Choice {
        private int index;
        private MessageContent message;
        private String finishReason;

        public MessageContent getMessage() {
            return message;
        }

        public String getFinishReason() {
            return finishReason;
        }
    }

    public static class MessageContent {
        private String role;
        private String content;

        public String getRole() {
            return role;
        }

        public String getContent() {
            return content;
        }
    }
}
