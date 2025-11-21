package main;

import main.ui.ConsoleUI;
import main.ui.AssistantGUI;

public class AIAssistant {
    
    public static void main(String[] args) {
        System.out.println("Starting AI Assistant Bot...\n");
        
        if (args.length > 0 && args[0].equalsIgnoreCase("--gui")) {
            System.out.println("Launching GUI mode...");
            AssistantGUI.main(args);
        } else {
            System.out.println("Launching Console mode...");
            System.out.println("(Use --gui flag to launch GUI mode)\n");
            ConsoleUI.main(args);
        }
    }
}
