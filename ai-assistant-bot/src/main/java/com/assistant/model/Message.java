package com.assistant.model;

import java.time.LocalDateTime;

public class Message {
    private String content;
    private String role;
    private LocalDateTime timestamp;

    public Message(String content, String role) {
        this.content = content;
        this.role = role;
        this.timestamp = LocalDateTime.now();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %s", timestamp, role, content);
    }
}
