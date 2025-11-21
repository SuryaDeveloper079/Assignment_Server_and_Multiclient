package com.assistant.handler;

import com.assistant.service.AIService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CommandHandler {
    private static final Logger logger = LoggerFactory.getLogger(CommandHandler.class);
    private final AIService aiService;

    public CommandHandler(AIService aiService) {
        this.aiService = aiService;
    }

    public String handleCommand(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Please enter a command or message.";
        }

        String trimmedInput = input.trim();

        if (trimmedInput.startsWith("/")) {
            return handleSystemCommand(trimmedInput);
        }

        return aiService.sendMessage(trimmedInput);
    }

    private String handleSystemCommand(String command) {
        String[] parts = command.split("\\s+", 2);
        String cmd = parts[0].toLowerCase();

        switch (cmd) {
            case "/help":
                return getHelpMessage();

            case "/clear":
                aiService.clearHistory();
                return "Conversation history cleared.";

            case "/history":
                return getHistoryInfo();

            case "/time":
                return "Current time: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            case "/calc":
                if (parts.length < 2) {
                    return "Usage: /calc <expression>";
                }
                return calculateExpression(parts[1]);

            case "/exit":
            case "/quit":
                return "EXIT";

            case "/about":
                return getAboutMessage();

            default:
                return "Unknown command: " + cmd + ". Type /help for available commands.";
        }
    }

    private String getHelpMessage() {
        return """
                Available Commands:
                /help       - Show this help message
                /clear      - Clear conversation history
                /history    - Show conversation history info
                /time       - Show current time
                /calc <exp> - Calculate mathematical expression
                /about      - About this assistant
                /exit       - Exit the application

                Just type your message to chat with the AI assistant!
                """;
    }

    private String getHistoryInfo() {
        int size = aiService.getHistorySize();
        return String.format("Conversation history: %d messages", size);
    }

    private String calculateExpression(String expression) {
        try {
            expression = expression.replaceAll("\\s+", "");
            double result = evaluateExpression(expression);
            return String.format("Result: %s = %.2f", expression, result);
        } catch (Exception e) {
            return "Error calculating expression: " + e.getMessage();
        }
    }

    private double evaluateExpression(String expression) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < expression.length()) ? expression.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < expression.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();

                double x;
                int startPos = this.pos;
                if (eat('(')) {
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(expression.substring(startPos, this.pos));
                } else {
                    throw new RuntimeException("Unexpected: " + (char)ch);
                }

                return x;
            }
        }.parse();
    }

    private String getAboutMessage() {
        return """
                AI Assistant Bot v1.0.0
                A personal AI assistant with multi-feature capabilities

                Features:
                - Natural language conversations
                - Built-in calculator
                - Time/date information
                - Conversation history management

                Built with Java and OpenAI API
                """;
    }
}
