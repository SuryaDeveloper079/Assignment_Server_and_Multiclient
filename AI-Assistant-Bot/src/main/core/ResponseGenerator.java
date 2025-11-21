package main.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class ResponseGenerator {
    private Random random;
    private String[] greetings = {
        "Hello! How can I assist you today?",
        "Hi there! What can I do for you?",
        "Greetings! I'm here to help!",
        "Hey! Ready to assist you!",
        "Hello! Nice to see you!"
    };
    
    private String[] farewells = {
        "Goodbye! Have a great day!",
        "See you later! Take care!",
        "Bye! Feel free to come back anytime!",
        "Farewell! It was nice talking to you!",
        "Take care! See you soon!"
    };
    
    private String[] jokes = {
        "Why do programmers prefer dark mode? Because light attracts bugs!",
        "Why did the Java developer wear glasses? Because they couldn't C#!",
        "How many programmers does it take to change a light bulb? None, that's a hardware problem!",
        "Why do programmers always mix up Halloween and Christmas? Because Oct 31 == Dec 25!",
        "What's a programmer's favorite hangout place? Foo Bar!",
        "Why did the programmer quit his job? Because he didn't get arrays!",
        "What do you call a programmer from Finland? Nerdic!",
        "Why do Java developers wear glasses? Because they don't see sharp!"
    };
    
    private String[] unknownResponses = {
        "I'm not sure I understand. Could you rephrase that?",
        "Hmm, I didn't quite get that. Can you try asking differently?",
        "I'm still learning! Could you ask that in another way?",
        "I'm not sure about that. Type 'help' to see what I can do!",
        "That's interesting, but I'm not sure how to help with that yet."
    };
    
    public ResponseGenerator() {
        this.random = new Random();
    }
    
    public String generateGreeting() {
        return greetings[random.nextInt(greetings.length)];
    }
    
    public String generateFarewell() {
        return farewells[random.nextInt(farewells.length)];
    }
    
    public String generateJoke() {
        return jokes[random.nextInt(jokes.length)];
    }
    
    public String generateUnknownResponse(String input) {
        return unknownResponses[random.nextInt(unknownResponses.length)];
    }
    
    public String generateHelp() {
        StringBuilder help = new StringBuilder();
        help.append("\n╔════════════════════════════════════════════════════════════╗\n");
        help.append("║           AI ASSISTANT BOT - HELP MENU                     ║\n");
        help.append("╠════════════════════════════════════════════════════════════╣\n");
        help.append("║ GENERAL COMMANDS:                                          ║\n");
        help.append("║  • hello/hi - Greet the assistant                          ║\n");
        help.append("║  • help - Show this help menu                              ║\n");
        help.append("║  • time - Get current time                                 ║\n");
        help.append("║  • date - Get current date                                 ║\n");
        help.append("║  • joke - Hear a funny joke                                ║\n");
        help.append("║  • history - View conversation history                     ║\n");
        help.append("║  • clear - Clear conversation history                      ║\n");
        help.append("║  • bye/exit - Exit the assistant                           ║\n");
        help.append("║                                                            ║\n");
        help.append("║ CALCULATOR:                                                ║\n");
        help.append("║  • calculate 5 + 3                                         ║\n");
        help.append("║  • what is 10 * 25                                         ║\n");
        help.append("║  • solve (15 + 5) * 2                                      ║\n");
        help.append("║                                                            ║\n");
        help.append("║ TASK MANAGEMENT:                                           ║\n");
        help.append("║  • add task Buy groceries                                  ║\n");
        help.append("║  • list tasks                                              ║\n");
        help.append("║  • complete task 1                                         ║\n");
        help.append("║  • remind me to call John                                  ║\n");
        help.append("║                                                            ║\n");
        help.append("║ WEATHER:                                                   ║\n");
        help.append("║  • weather in New York                                     ║\n");
        help.append("║  • what's the temperature                                  ║\n");
        help.append("║                                                            ║\n");
        help.append("║ WEB SEARCH:                                                ║\n");
        help.append("║  • search for Java tutorials                               ║\n");
        help.append("║  • find information about AI                               ║\n");
        help.append("╚════════════════════════════════════════════════════════════╝\n");
        
        return help.toString();
    }
    
    public String getCurrentTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
        return "The current time is: " + now.format(formatter);
    }
    
    public String getCurrentDate() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
        return "Today's date is: " + now.format(formatter);
    }
}
