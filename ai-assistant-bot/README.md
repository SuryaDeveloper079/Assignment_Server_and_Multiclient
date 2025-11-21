# AI Assistant Bot

A powerful personal AI assistant built with Java that provides natural language conversations, built-in utilities, and extensible command system.

## Features

- **Natural Language AI**: Chat with an AI assistant powered by OpenAI's API
- **Conversation Memory**: Maintains context throughout your conversation
- **Built-in Calculator**: Perform mathematical calculations
- **Command System**: Easy-to-use commands for various utilities
- **Configurable**: Customize bot behavior through configuration files
- **Logging**: Comprehensive logging for debugging and monitoring

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- OpenAI API key (or compatible API)

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd ai-assistant-bot
```

2. Build the project:
```bash
mvn clean package
```

3. Set up your API key (choose one method):

   **Method 1: Environment Variable (Recommended)**
   ```bash
   export OPENAI_API_KEY=your_api_key_here
   ```

   **Method 2: Configuration File**
   Edit `src/main/resources/config.properties` and add:
   ```properties
   ai.api.key=your_api_key_here
   ```

## Usage

### Running the Application

After building, run the application:

```bash
java -jar target/ai-assistant-bot-1.0.0.jar
```

Or using Maven:

```bash
mvn exec:java -Dexec.mainClass="com.assistant.bot.AssistantBot"
```

### Available Commands

- `/help` - Display all available commands
- `/clear` - Clear conversation history
- `/history` - Show conversation history information
- `/time` - Display current date and time
- `/calc <expression>` - Calculate mathematical expressions
  - Example: `/calc 2 + 2 * 3`
- `/about` - Show information about the bot
- `/exit` or `/quit` - Exit the application

### Example Usage

```
> Hello!
Assistant: Hello! How can I help you today?

> /calc 15 * 8 + 20
Assistant: Result: 15*8+20 = 140.00

> What is the capital of France?
Assistant: The capital of France is Paris.

> /exit
Goodbye! Thanks for using Assistant!
```

## Configuration

Edit `src/main/resources/config.properties` to customize:

```properties
# AI Service Configuration
ai.api.url=https://api.openai.com/v1/chat/completions
ai.model=gpt-3.5-turbo
ai.temperature=0.7
ai.max.tokens=1000

# Bot Configuration
bot.name=Assistant
bot.prefix=>
```

### Configuration Parameters

- `ai.api.url`: API endpoint URL
- `ai.model`: AI model to use (e.g., gpt-3.5-turbo, gpt-4)
- `ai.temperature`: Response randomness (0.0-2.0, default 0.7)
- `ai.max.tokens`: Maximum tokens in response (default 1000)
- `bot.name`: Name displayed by the bot
- `bot.prefix`: Command prompt prefix

## Project Structure

```
ai-assistant-bot/
├── src/
│   ├── main/
│   │   ├── java/com/assistant/
│   │   │   ├── bot/            # Main application
│   │   │   ├── config/         # Configuration management
│   │   │   ├── handler/        # Command handlers
│   │   │   ├── model/          # Data models
│   │   │   ├── service/        # AI service integration
│   │   │   └── utils/          # Utility classes
│   │   └── resources/
│   │       ├── config.properties
│   │       └── logback.xml
│   └── test/
│       └── java/com/assistant/
├── pom.xml
└── README.md
```

## Development

### Building from Source

```bash
mvn clean compile
```

### Running Tests

```bash
mvn test
```

### Creating Executable JAR

```bash
mvn clean package
```

The executable JAR will be created in `target/ai-assistant-bot-1.0.0.jar`

## Extending the Bot

### Adding New Commands

1. Open `src/main/java/com/assistant/handler/CommandHandler.java`
2. Add a new case in the `handleSystemCommand` method:

```java
case "/mycommand":
    return handleMyCommand(parts);
```

3. Implement your command handler method:

```java
private String handleMyCommand(String[] parts) {
    // Your command logic here
    return "Command response";
}
```

### Using Alternative AI APIs

The bot can work with any OpenAI-compatible API. Just update the `ai.api.url` in the configuration file.

## Logging

Logs are stored in the `logs/` directory:
- `assistant-bot.log` - Current log file
- Rotated daily with 7-day retention

Configure logging in `src/main/resources/logback.xml`

## Troubleshooting

### API Key Not Found

**Error**: "Error: API key not configured"

**Solution**: Ensure you've set the OPENAI_API_KEY environment variable or added it to config.properties

### Connection Timeout

**Error**: "Error: Failed to communicate with AI service"

**Solution**: Check your internet connection and verify the API URL is correct

### Maven Build Fails

**Solution**: Ensure you're using Java 17+ and Maven 3.6+:
```bash
java -version
mvn -version
```

## Dependencies

- OkHttp 4.12.0 - HTTP client
- Gson 2.10.1 - JSON processing
- SLF4J 2.0.9 - Logging API
- Logback 1.4.11 - Logging implementation
- JUnit 5.9.3 - Testing framework

## License

This project is open source and available under the MIT License.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## Support

For issues, questions, or contributions, please open an issue on the project repository.

## Acknowledgments

- Built with Java and Maven
- Powered by OpenAI API
- Uses OkHttp for HTTP communication
