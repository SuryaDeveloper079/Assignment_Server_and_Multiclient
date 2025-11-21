package com.assistant.bot;

import com.assistant.config.AppConfig;
import com.assistant.handler.CommandHandler;
import com.assistant.service.AIService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AssistantBot {
    private static final Logger logger = LoggerFactory.getLogger(AssistantBot.class);
    private final CommandHandler commandHandler;
    private final AppConfig config;
    private boolean running;

    public AssistantBot() {
        this.config = AppConfig.getInstance();
        AIService aiService = new AIService();
        this.commandHandler = new CommandHandler(aiService);
        this.running = false;
    }

    public void start() {
        running = true;
        printWelcomeMessage();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            while (running) {
                System.out.print("\n" + config.getBotPrefix() + " ");
                String input = reader.readLine();

                if (input == null) {
                    break;
                }

                String response = commandHandler.handleCommand(input);

                if ("EXIT".equals(response)) {
                    System.out.println("\nGoodbye! Thanks for using " + config.getBotName() + "!");
                    running = false;
                } else {
                    System.out.println("\n" + config.getBotName() + ": " + response);
                }
            }
        } catch (IOException e) {
            logger.error("Error reading input", e);
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void printWelcomeMessage() {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║     Welcome to " + config.getBotName() + " - Your Personal AI Assistant     ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("\nType /help for available commands or just start chatting!");
        System.out.println("Type /exit to quit\n");
    }

    public void stop() {
        running = false;
    }

    public static void main(String[] args) {
        logger.info("Starting AI Assistant Bot");

        AssistantBot bot = new AssistantBot();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.info("Shutting down AI Assistant Bot");
            bot.stop();
        }));

        bot.start();
    }
}
