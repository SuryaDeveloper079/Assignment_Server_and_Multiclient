package main.features;

import java.util.Random;

public class WebSearch {
    private Random random;
    
    public WebSearch() {
        this.random = new Random();
    }
    
    public String search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return "Please provide a search query.";
        }
        
        StringBuilder result = new StringBuilder();
        result.append("\n╔════════════════════════════════════════════════════════════╗\n");
        result.append(String.format("║  Search Results for: %-38s ║\n", truncate(query, 38)));
        result.append("╠════════════════════════════════════════════════════════════╣\n");
        result.append("║                                                            ║\n");
        
        String[] sampleResults = generateSampleResults(query);
        
        for (int i = 0; i < sampleResults.length; i++) {
            result.append(String.format("║  %d. %-54s ║\n", i + 1, truncate(sampleResults[i], 54)));
            result.append("║     https://example.com/result-").append(i + 1).append(" ".repeat(23)).append("║\n");
            if (i < sampleResults.length - 1) {
                result.append("║                                                            ║\n");
            }
        }
        
        result.append("║                                                            ║\n");
        result.append("╚════════════════════════════════════════════════════════════╝\n");
        result.append("\n⚠ Note: This is a simulated search for demonstration purposes.\n");
        result.append("   For real web search, integrate with a search API.\n");
        
        return result.toString();
    }
    
    private String[] generateSampleResults(String query) {
        String[] templates = {
            "Complete guide to " + query,
            "Everything you need to know about " + query,
            "Top 10 tips for " + query,
            query + " - Wikipedia",
            "Best practices for " + query
        };
        
        int numResults = 3 + random.nextInt(3);
        String[] results = new String[Math.min(numResults, templates.length)];
        
        for (int i = 0; i < results.length; i++) {
            results[i] = templates[i];
        }
        
        return results;
    }
    
    private String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
}
