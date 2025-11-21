package main.features;

import java.util.Random;

public class WeatherService {
    private Random random;
    private String[] weatherConditions = {
        "Sunny", "Partly Cloudy", "Cloudy", "Rainy", "Stormy", "Snowy", "Foggy", "Windy"
    };
    
    private String[] weatherDescriptions = {
        "Perfect weather for outdoor activities!",
        "Great day to go for a walk!",
        "Might want to bring an umbrella.",
        "Stay indoors and stay cozy!",
        "Beautiful weather today!",
        "A bit chilly, dress warmly!",
        "Ideal conditions for a picnic!"
    };
    
    public WeatherService() {
        this.random = new Random();
    }
    
    public String getWeather(String location) {
        String condition = weatherConditions[random.nextInt(weatherConditions.length)];
        int temperature = 15 + random.nextInt(20);
        int humidity = 40 + random.nextInt(40);
        int windSpeed = 5 + random.nextInt(20);
        String description = weatherDescriptions[random.nextInt(weatherDescriptions.length)];
        
        StringBuilder weather = new StringBuilder();
        weather.append("\n╔════════════════════════════════════════════════════════════╗\n");
        weather.append(String.format("║  Weather for: %-44s ║\n", truncate(location, 44)));
        weather.append("╠════════════════════════════════════════════════════════════╣\n");
        weather.append(String.format("║  Condition:    %-44s ║\n", condition));
        weather.append(String.format("║  Temperature:  %d°C (feels like %d°C)%s║\n", 
            temperature, temperature - 2, " ".repeat(Math.max(0, 19 - String.valueOf(temperature).length()))));
        weather.append(String.format("║  Humidity:     %d%%%s║\n", 
            humidity, " ".repeat(Math.max(0, 45 - String.valueOf(humidity).length()))));
        weather.append(String.format("║  Wind Speed:   %d km/h%s║\n", 
            windSpeed, " ".repeat(Math.max(0, 39 - String.valueOf(windSpeed).length()))));
        weather.append("╠════════════════════════════════════════════════════════════╣\n");
        weather.append(String.format("║  %s%-44s ║\n", "💡 ", truncate(description, 44)));
        weather.append("╚════════════════════════════════════════════════════════════╝\n");
        weather.append("\n⚠ Note: This is simulated weather data for demonstration purposes.\n");
        
        return weather.toString();
    }
    
    private String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
}
