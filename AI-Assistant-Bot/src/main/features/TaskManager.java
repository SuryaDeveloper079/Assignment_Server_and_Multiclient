package main.features;

import main.utils.DataStorage;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TaskManager {
    private List<Task> tasks;
    private DataStorage dataStorage;
    private int nextId;
    
    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.dataStorage = new DataStorage();
        this.nextId = 1;
        loadTasks();
    }
    
    public String addTask(String description) {
        if (description == null || description.trim().isEmpty()) {
            return "Please provide a task description.";
        }
        
        Task task = new Task(nextId++, description.trim());
        tasks.add(task);
        
        return String.format("✓ Task added successfully! (ID: %d)\n  \"%s\"", task.getId(), task.getDescription());
    }
    
    public String listTasks() {
        if (tasks.isEmpty()) {
            return "You have no tasks. Add one with 'add task [description]'";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔════════════════════════════════════════════════════════════╗\n");
        sb.append("║                      YOUR TASKS                            ║\n");
        sb.append("╠════════════════════════════════════════════════════════════╣\n");
        
        int pendingCount = 0;
        int completedCount = 0;
        
        for (Task task : tasks) {
            if (!task.isCompleted()) {
                sb.append(String.format("║ [%d] ☐ %-52s ║\n", task.getId(), truncate(task.getDescription(), 52)));
                sb.append(String.format("║     Created: %-46s ║\n", task.getCreatedAt()));
                pendingCount++;
            }
        }
        
        if (pendingCount > 0 && hasCompletedTasks()) {
            sb.append("╠════════════════════════════════════════════════════════════╣\n");
            sb.append("║                   COMPLETED TASKS                          ║\n");
            sb.append("╠════════════════════════════════════════════════════════════╣\n");
        }
        
        for (Task task : tasks) {
            if (task.isCompleted()) {
                sb.append(String.format("║ [%d] ☑ %-52s ║\n", task.getId(), truncate(task.getDescription(), 52)));
                sb.append(String.format("║     Completed: %-44s ║\n", task.getCompletedAt()));
                completedCount++;
            }
        }
        
        sb.append("╠════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ Total: %d tasks (%d pending, %d completed)%s║\n", 
            tasks.size(), pendingCount, completedCount, 
            " ".repeat(Math.max(0, 21 - String.valueOf(tasks.size()).length() - 
                      String.valueOf(pendingCount).length() - String.valueOf(completedCount).length()))));
        sb.append("╚════════════════════════════════════════════════════════════╝\n");
        
        return sb.toString();
    }
    
    public String completeTask(String taskIdStr) {
        try {
            int taskId = Integer.parseInt(taskIdStr);
            
            for (Task task : tasks) {
                if (task.getId() == taskId) {
                    if (task.isCompleted()) {
                        return "This task is already completed!";
                    }
                    task.setCompleted(true);
                    return String.format("✓ Task %d marked as completed!\n  \"%s\"", taskId, task.getDescription());
                }
            }
            
            return "Task not found. Use 'list tasks' to see all tasks.";
            
        } catch (NumberFormatException e) {
            return "Invalid task ID. Please provide a number.";
        }
    }
    
    public String deleteTask(String taskIdStr) {
        try {
            int taskId = Integer.parseInt(taskIdStr);
            
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getId() == taskId) {
                    Task removed = tasks.remove(i);
                    return String.format("Task %d deleted: \"%s\"", taskId, removed.getDescription());
                }
            }
            
            return "Task not found.";
            
        } catch (NumberFormatException e) {
            return "Invalid task ID.";
        }
    }
    
    private boolean hasCompletedTasks() {
        return tasks.stream().anyMatch(Task::isCompleted);
    }
    
    private String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
    
    public void saveTasks() {
        dataStorage.saveTasks(tasks);
    }
    
    private void loadTasks() {
        List<Task> loadedTasks = dataStorage.loadTasks();
        if (loadedTasks != null && !loadedTasks.isEmpty()) {
            this.tasks = loadedTasks;
            this.nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
        }
    }
    
    public static class Task {
        private int id;
        private String description;
        private boolean completed;
        private String createdAt;
        private String completedAt;
        
        public Task(int id, String description) {
            this.id = id;
            this.description = description;
            this.completed = false;
            this.createdAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            this.completedAt = null;
        }
        
        public int getId() {
            return id;
        }
        
        public String getDescription() {
            return description;
        }
        
        public boolean isCompleted() {
            return completed;
        }
        
        public void setCompleted(boolean completed) {
            this.completed = completed;
            if (completed) {
                this.completedAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            }
        }
        
        public String getCreatedAt() {
            return createdAt;
        }
        
        public String getCompletedAt() {
            return completedAt;
        }
    }
}
