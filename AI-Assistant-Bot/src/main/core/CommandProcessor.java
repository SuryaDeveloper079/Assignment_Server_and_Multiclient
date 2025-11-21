package main.core;

import java.util.*;
import java.util.regex.*;

public class CommandProcessor {
    private Map<String, Pattern> commandPatterns;
    
    public CommandProcessor() {
        commandPatterns = new HashMap<>();
        initializePatterns();
    }
    
    private void initializePatterns() {
        commandPatterns.put("GREETING", Pattern.compile(
            "(?i)^(hi|hello|hey|greetings|good morning|good afternoon|good evening).*"
        ));
        
        commandPatterns.put("FAREWELL", Pattern.compile(
            "(?i).*(bye|goodbye|see you|farewell|exit|quit).*"
        ));
        
        commandPatterns.put("CALCULATE", Pattern.compile(
            "(?i).*(calculate|compute|solve|what is|what's).*[0-9+\\-*/()]+.*"
        ));
        
        commandPatterns.put("ADD_TASK", Pattern.compile(
            "(?i).*(add task|create task|new task|remind me|remember to).*"
        ));
        
        commandPatterns.put("LIST_TASKS", Pattern.compile(
            "(?i).*(list tasks|show tasks|my tasks|what are my tasks|view tasks).*"
        ));
        
        commandPatterns.put("COMPLETE_TASK", Pattern.compile(
            "(?i).*(complete task|finish task|done task|mark task).*"
        ));
        
        commandPatterns.put("WEATHER", Pattern.compile(
            "(?i).*(weather|temperature|forecast|how's the weather).*"
        ));
        
        commandPatterns.put("SEARCH", Pattern.compile(
            "(?i).*(search|find|look up|google).*"
        ));
        
        commandPatterns.put("HELP", Pattern.compile(
            "(?i).*(help|what can you do|commands|features).*"
        ));
        
        commandPatterns.put("TIME", Pattern.compile(
            "(?i).*(what time|current time|time now).*"
        ));
        
        commandPatterns.put("DATE", Pattern.compile(
            "(?i).*(what date|today's date|current date|what day).*"
        ));
        
        commandPatterns.put("HISTORY", Pattern.compile(
            "(?i).*(history|conversation history|show history).*"
        ));
        
        commandPatterns.put("CLEAR", Pattern.compile(
            "(?i).*(clear|clear history|reset).*"
        ));
        
        commandPatterns.put("JOKE", Pattern.compile(
            "(?i).*(tell me a joke|joke|make me laugh|something funny).*"
        ));
    }
    
    public String identifyCommand(String input) {
        for (Map.Entry<String, Pattern> entry : commandPatterns.entrySet()) {
            Matcher matcher = entry.getValue().matcher(input);
            if (matcher.matches()) {
                return entry.getKey();
            }
        }
        return "UNKNOWN";
    }
    
    public Map<String, String> extractParameters(String input, String command) {
        Map<String, String> parameters = new HashMap<>();
        
        switch (command) {
            case "CALCULATE":
                parameters.put("expression", extractExpression(input));
                break;
                
            case "ADD_TASK":
                parameters.put("task", extractTask(input));
                break;
                
            case "COMPLETE_TASK":
                parameters.put("taskId", extractTaskId(input));
                break;
                
            case "WEATHER":
                parameters.put("location", extractLocation(input));
                break;
                
            case "SEARCH":
                parameters.put("query", extractSearchQuery(input));
                break;
        }
        
        return parameters;
    }
    
    private String extractExpression(String input) {
        Pattern pattern = Pattern.compile("[0-9+\\-*/().\\s]+");
        Matcher matcher = pattern.matcher(input);
        
        if (matcher.find()) {
            return matcher.group().trim();
        }
        
        return input;
    }
    
    private String extractTask(String input) {
        String[] keywords = {"add task", "create task", "new task", "remind me to", "remember to"};
        
        for (String keyword : keywords) {
            int index = input.toLowerCase().indexOf(keyword);
            if (index != -1) {
                return input.substring(index + keyword.length()).trim();
            }
        }
        
        return input;
    }
    
    private String extractTaskId(String input) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(input);
        
        if (matcher.find()) {
            return matcher.group();
        }
        
        return "";
    }
    
    private String extractLocation(String input) {
        String[] keywords = {"weather in", "weather for", "forecast for", "temperature in"};
        
        for (String keyword : keywords) {
            int index = input.toLowerCase().indexOf(keyword);
            if (index != -1) {
                return input.substring(index + keyword.length()).trim();
            }
        }
        
        return "current location";
    }
    
    private String extractSearchQuery(String input) {
        String[] keywords = {"search for", "search", "find", "look up", "google"};
        
        for (String keyword : keywords) {
            int index = input.toLowerCase().indexOf(keyword);
            if (index != -1) {
                return input.substring(index + keyword.length()).trim();
            }
        }
        
        return input;
    }
}
