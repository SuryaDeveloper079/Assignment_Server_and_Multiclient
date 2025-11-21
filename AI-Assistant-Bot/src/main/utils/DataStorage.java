package main.utils;

import main.features.TaskManager.Task;
import java.io.*;
import java.util.*;

public class DataStorage {
    private static final String DATA_DIR = "data";
    private static final String TASKS_FILE = DATA_DIR + "/tasks.txt";
    
    public DataStorage() {
        createDataDirectory();
    }
    
    private void createDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    public void saveTasks(List<Task> tasks) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TASKS_FILE))) {
            for (Task task : tasks) {
                writer.println(task.getId() + "|" + 
                             task.getDescription() + "|" + 
                             task.isCompleted() + "|" + 
                             task.getCreatedAt() + "|" + 
                             (task.getCompletedAt() != null ? task.getCompletedAt() : ""));
            }
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }
    
    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(TASKS_FILE);
        
        if (!file.exists()) {
            return tasks;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 4) {
                    int id = Integer.parseInt(parts[0]);
                    String description = parts[1];
                    boolean completed = Boolean.parseBoolean(parts[2]);
                    
                    Task task = new Task(id, description);
                    if (completed) {
                        task.setCompleted(true);
                    }
                    
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
        }
        
        return tasks;
    }
    
    public void saveConversationHistory(List<String> history) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "/history.txt"))) {
            for (String entry : history) {
                writer.println(entry);
            }
        } catch (IOException e) {
            System.err.println("Error saving conversation history: " + e.getMessage());
        }
    }
    
    public List<String> loadConversationHistory() {
        List<String> history = new ArrayList<>();
        File file = new File(DATA_DIR + "/history.txt");
        
        if (!file.exists()) {
            return history;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error loading conversation history: " + e.getMessage());
        }
        
        return history;
    }
}
