package main.ui;

import main.core.BotEngine;
import java.util.Scanner;

public class ConsoleUI {
    private BotEngine botEngine;
    private Scanner scanner;
    private boolean running;
    
    public ConsoleUI() {
        this.botEngine = new BotEngine();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }
    
    public void start() {
        displayWelcomeBanner();
        
        while (running) {
            System.out.print("\n> ");
            String input = scanner.nextLine();
            
            if (input.trim().isEmpty()) {
                continue;
            }
            
            if (isExitCommand(input)) {
                handleExit();
                break;
            }
            
            String response = botEngine.processInput(input);
            System.out.println("\n" + response);
        }
        
        scanner.close();
    }
    
    private void displayWelcomeBanner() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║              🤖 AI ASSISTANT BOT v1.0 🤖                   ║");
        System.out.println("║                                                            ║");
        System.out.println("║         Your Personal AI-Powered Assistant                 ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n  Welcome! I'm your AI assistant, ready to help you with:");
        System.out.println("  • Calculations and math problems");
        System.out.println("  • Task management and reminders");
        System.out.println("  • Weather information");
        System.out.println("  • Web searches");
        System.out.println("  • And much more!");
        System.out.println("\n  Type 'help' to see all available commands.");
        System.out.println("  Type 'exit' or 'quit' to close the assistant.");
        System.out.println("\n" + "─".repeat(60));
    }
    
    private boolean isExitCommand(String input) {
        String lowerInput = input.toLowerCase().trim();
        return lowerInput.equals("exit") || 
               lowerInput.equals("quit") || 
               lowerInput.equals("bye") || 
               lowerInput.equals("goodbye");
    }
    
    private void handleExit() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║              Thank you for using AI Assistant!             ║");
        System.out.println("║                                                            ║");
        System.out.println("║                    See you next time! 👋                   ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        botEngine.shutdown();
        running = false;
    }
    
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI();
        ui.start();
    }
}
