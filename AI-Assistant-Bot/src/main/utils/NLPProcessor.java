package main.utils;

import java.util.*;
import java.util.regex.*;

public class NLPProcessor {
    private Map<String, List<String>> intentKeywords;
    
    public NLPProcessor() {
        intentKeywords = new HashMap<>();
        initializeIntentKeywords();
    }
    
    private void initializeIntentKeywords() {
        intentKeywords.put("GREETING", Arrays.asList(
            "hi", "hello", "hey", "greetings", "good morning", "good afternoon", "good evening"
        ));
        
        intentKeywords.put("FAREWELL", Arrays.asList(
            "bye", "goodbye", "see you", "farewell", "exit", "quit", "close"
        ));
        
        intentKeywords.put("CALCULATE", Arrays.asList(
            "calculate", "compute", "solve", "what is", "what's", "math", "add", "subtract", "multiply", "divide"
        ));
        
        intentKeywords.put("ADD_TASK", Arrays.asList(
            "add task", "create task", "new task", "remind me", "remember to", "todo"
        ));
        
        intentKeywords.put("LIST_TASKS", Arrays.asList(
            "list tasks", "show tasks", "my tasks", "view tasks", "all tasks"
        ));
        
        intentKeywords.put("COMPLETE_TASK", Arrays.asList(
            "complete task", "finish task", "done task", "mark task", "task done"
        ));
        
        intentKeywords.put("WEATHER", Arrays.asList(
            "weather", "temperature", "forecast", "climate", "how's the weather"
        ));
        
        intentKeywords.put("SEARCH", Arrays.asList(
            "search", "find", "look up", "google", "search for"
        ));
        
        intentKeywords.put("HELP", Arrays.asList(
            "help", "what can you do", "commands", "features", "assist"
        ));
        
        intentKeywords.put("TIME", Arrays.asList(
            "time", "what time", "current time", "time now"
        ));
        
        intentKeywords.put("DATE", Arrays.asList(
            "date", "what date", "today's date", "current date", "what day"
        ));
        
        intentKeywords.put("HISTORY", Arrays.asList(
            "history", "conversation history", "show history", "past conversation"
        ));
        
        intentKeywords.put("CLEAR", Arrays.asList(
            "clear", "clear history", "reset", "clear conversation"
        ));
        
        intentKeywords.put("JOKE", Arrays.asList(
            "joke", "tell me a joke", "make me laugh", "something funny", "funny"
        ));
    }
    
    public String detectIntent(String input) {
        String lowerInput = input.toLowerCase();
        
        Map<String, Integer> intentScores = new HashMap<>();
        
        for (Map.Entry<String, List<String>> entry : intentKeywords.entrySet()) {
            String intent = entry.getKey();
            List<String> keywords = entry.getValue();
            
            int score = 0;
            for (String keyword : keywords) {
                if (lowerInput.contains(keyword)) {
                    score += keyword.split(" ").length;
                }
            }
            
            if (score > 0) {
                intentScores.put(intent, score);
            }
        }
        
        if (intentScores.isEmpty()) {
            if (containsNumbers(input)) {
                return "CALCULATE";
            }
            return "UNKNOWN";
        }
        
        return intentScores.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .get()
            .getKey();
    }
    
    public Map<String, String> extractEntities(String input) {
        Map<String, String> entities = new HashMap<>();
        
        Pattern numberPattern = Pattern.compile("\\d+");
        Matcher numberMatcher = numberPattern.matcher(input);
        if (numberMatcher.find()) {
            entities.put("number", numberMatcher.group());
        }
        
        Pattern expressionPattern = Pattern.compile("[0-9+\\-*/().\\s]+");
        Matcher expressionMatcher = expressionPattern.matcher(input);
        if (expressionMatcher.find()) {
            entities.put("expression", expressionMatcher.group().trim());
        }
        
        return entities;
    }
    
    private boolean containsNumbers(String input) {
        return input.matches(".*\\d+.*");
    }
    
    public double calculateSimilarity(String str1, String str2) {
        String[] words1 = str1.toLowerCase().split("\\s+");
        String[] words2 = str2.toLowerCase().split("\\s+");
        
        Set<String> set1 = new HashSet<>(Arrays.asList(words1));
        Set<String> set2 = new HashSet<>(Arrays.asList(words2));
        
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        
        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);
        
        return union.isEmpty() ? 0.0 : (double) intersection.size() / union.size();
    }
}
