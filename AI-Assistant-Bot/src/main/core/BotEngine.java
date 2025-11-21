package main.core;

import main.features.*;
import main.utils.NLPProcessor;
import java.util.*;

public class BotEngine {
    private NLPProcessor nlpProcessor;
    private CommandProcessor commandProcessor;
    private ResponseGenerator responseGenerator;
    private Calculator calculator;
    private TaskManager taskManager;
    private WeatherService weatherService;
    private WebSearch webSearch;
    private List<String> conversationHistory;
    private Map<String, String> context;
    
    public BotEngine() {
        this.nlpProcessor = new NLPProcessor();
        this.commandProcessor = new CommandProcessor();
        this.responseGenerator = new ResponseGenerator();
        this.calculator = new Calculator();
        this.taskManager = new TaskManager();
        this.weatherService = new WeatherService();
        this.webSearch = new WebSearch();
        this.conversationHistory = new ArrayList<>();
        this.context = new HashMap<>();
        
        System.out.println("AI Assistant Bot initialized successfully!");
    }
    
    public String processInput(String userInput) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return "I didn't catch that. Could you please say something?";
        }
        
        conversationHistory.add("User: " + userInput);
        
        String intent = nlpProcessor.detectIntent(userInput);
        Map<String, String> entities = nlpProcessor.extractEntities(userInput);
        
        String response = executeCommand(intent, entities, userInput);
        
        conversationHistory.add("Bot: " + response);
        
        return response;
    }
    
    private String executeCommand(String intent, Map<String, String> entities, String input) {
        String response;
        
        switch (intent) {
            case "GREETING":
                response = responseGenerator.generateGreeting();
                break;
                
            case "FAREWELL":
                response = responseGenerator.generateFarewell();
                break;
                
            case "CALCULATE":
                String expression = entities.getOrDefault("expression", input);
                response = calculator.calculate(expression);
                break;
                
            case "ADD_TASK":
                String task = entities.getOrDefault("task", input);
                response = taskManager.addTask(task);
                break;
                
            case "LIST_TASKS":
                response = taskManager.listTasks();
                break;
                
            case "COMPLETE_TASK":
                String taskId = entities.getOrDefault("taskId", "");
                response = taskManager.completeTask(taskId);
                break;
                
            case "WEATHER":
                String location = entities.getOrDefault("location", "current location");
                response = weatherService.getWeather(location);
                break;
                
            case "SEARCH":
                String query = entities.getOrDefault("query", input);
                response = webSearch.search(query);
                break;
                
            case "HELP":
                response = responseGenerator.generateHelp();
                break;
                
            case "TIME":
                response = responseGenerator.getCurrentTime();
                break;
                
            case "DATE":
                response = responseGenerator.getCurrentDate();
                break;
                
            case "HISTORY":
                response = getConversationHistory();
                break;
                
            case "CLEAR":
                conversationHistory.clear();
                response = "Conversation history cleared!";
                break;
                
            case "JOKE":
                response = responseGenerator.generateJoke();
                break;
                
            case "UNKNOWN":
            default:
                response = responseGenerator.generateUnknownResponse(input);
                break;
        }
        
        return response;
    }
    
    public String getConversationHistory() {
        if (conversationHistory.isEmpty()) {
            return "No conversation history yet.";
        }
        
        StringBuilder history = new StringBuilder("Conversation History:\n");
        history.append("=".repeat(50)).append("\n");
        
        int start = Math.max(0, conversationHistory.size() - 10);
        for (int i = start; i < conversationHistory.size(); i++) {
            history.append(conversationHistory.get(i)).append("\n");
        }
        
        return history.toString();
    }
    
    public void shutdown() {
        taskManager.saveTasks();
        System.out.println("AI Assistant Bot shutting down. Goodbye!");
    }
}
