# Quick Start Guide

Get your AI Assistant Bot up and running in 5 minutes!

## Step 1: Prerequisites

Make sure you have:
- Java 17+ installed (`java -version`)
- Maven 3.6+ installed (`mvn -version`)
- An OpenAI API key (get one at https://platform.openai.com/api-keys)

## Step 2: Build the Project

```bash
cd ai-assistant-bot
mvn clean package
```

## Step 3: Set Your API Key

```bash
export OPENAI_API_KEY=sk-your-api-key-here
```

## Step 4: Run the Bot

```bash
java -jar target/ai-assistant-bot-1.0.0.jar
```

## Step 5: Start Chatting!

```
> Hello!
Assistant: Hello! How can I help you today?

> Tell me a joke
Assistant: Why did the Java developer quit his job?
Because he didn't get arrays!

> /calc 25 * 4
Assistant: Result: 25*4 = 100.00

> /exit
Goodbye!
```

## Common Commands

- Type normally to chat with AI
- `/help` - See all commands
- `/calc <expression>` - Calculate math
- `/time` - Show current time
- `/clear` - Clear conversation history
- `/exit` - Quit

## Troubleshooting

**Problem**: "API key not configured"
**Solution**: Make sure you exported OPENAI_API_KEY environment variable

**Problem**: "Connection timeout"
**Solution**: Check your internet connection

**Problem**: "Command not found"
**Solution**: Make sure to include the `/` prefix for commands

## Next Steps

- Read the full [README.md](README.md) for detailed documentation
- Customize settings in `src/main/resources/config.properties`
- Add your own commands by editing `CommandHandler.java`

Enjoy your AI Assistant! 🤖
