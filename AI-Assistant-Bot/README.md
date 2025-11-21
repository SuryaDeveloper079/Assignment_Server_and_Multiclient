# 🤖 AI Assistant Bot

A comprehensive personal AI assistant built in Java with natural language processing capabilities, featuring both CLI and GUI interfaces.

## 📋 Features

### Core Capabilities
- **Natural Language Processing**: Understands user intent through pattern matching and keyword analysis
- **Conversation History**: Maintains context throughout the session
- **Multiple Interfaces**: Both command-line and graphical user interfaces

### Built-in Features
1. **Calculator** 
   - Evaluate mathematical expressions
   - Support for basic operations (+, -, *, /)
   - Parentheses support for complex calculations

2. **Task Manager**
   - Add, list, and complete tasks
   - Persistent storage of tasks
   - Task tracking with timestamps

3. **Weather Service**
   - Get weather information for any location
   - Temperature, humidity, and wind speed
   - Weather condition descriptions

4. **Web Search**
   - Simulated web search functionality
   - Search result generation
   - Ready for API integration

5. **General Utilities**
   - Current time and date
   - Jokes and entertainment
   - Help system
   - Conversation history management

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Terminal/Command Prompt access

### Installation

1. **Clone or download the project**
   ```bash
   cd AI-Assistant-Bot
   ```

2. **Compile the project**
   
   **Linux/Mac:**
   ```bash
   chmod +x compile.sh
   ./compile.sh
   ```
   
   **Windows:**
   ```cmd
   compile.bat
   ```

3. **Run the application**
   
   **Console Mode (Linux/Mac):**
   ```bash
   chmod +x run.sh
   ./run.sh
   ```
   
   **Console Mode (Windows):**
   ```cmd
   run.bat
   ```
   
   **GUI Mode (Linux/Mac):**
   ```bash
   ./run.sh --gui
   ```
   
   **GUI Mode (Windows):**
   ```cmd
   run.bat --gui
   ```

## 💬 Usage Examples

### Calculator
```
> calculate 25 + 17
The result is: 42

> what is (10 + 5) * 2
The result is: 30
```

### Task Management
```
> add task Buy groceries
✓ Task added successfully! (ID: 1)
  "Buy groceries"

> list tasks
[Shows all tasks with IDs and status]

> complete task 1
✓ Task 1 marked as completed!
```

### Weather
```
> weather in New York
[Displays weather information for New York]

> what's the temperature
[Shows current temperature and conditions]
```

### Web Search
```
> search for Java tutorials
[Displays search results]

> find information about AI
[Shows relevant search results]
```

### General Commands
```
> hello
Hello! How can I assist you today?

> what time is it
The current time is: 02:30:45 PM

> tell me a joke
Why do programmers prefer dark mode? Because light attracts bugs!

> help
[Displays comprehensive help menu]

> history
[Shows conversation history]

> bye
[Exits the application]
```

## 📁 Project Structure

```
AI-Assistant-Bot/
├── src/
│   └── main/
│       ├── AIAssistant.java          # Main entry point
│       ├── core/
│       │   ├── BotEngine.java        # Core processing engine
│       │   ├── CommandProcessor.java # Command parsing
│       │   └── ResponseGenerator.java # Response generation
│       ├── features/
│       │   ├── Calculator.java       # Math calculations
│       │   ├── TaskManager.java      # Task management
│       │   ├── WeatherService.java   # Weather information
│       │   └── WebSearch.java        # Web search
│       ├── ui/
│       │   ├── ConsoleUI.java        # CLI interface
│       │   └── AssistantGUI.java     # GUI interface
│       └── utils/
│           ├── NLPProcessor.java     # Natural language processing
│           └── DataStorage.java      # Data persistence
├── data/                              # Persistent data storage
├── bin/                               # Compiled classes
├── compile.sh / compile.bat          # Compilation scripts
├── run.sh / run.bat                  # Run scripts
└── README.md                         # This file
```

## 🎨 GUI Features

The graphical interface includes:
- Modern, user-friendly design
- Real-time chat interface
- Timestamp for each message
- Color-coded messages (User vs Bot)
- Clear chat functionality
- Scrollable conversation history

## 🔧 Customization

### Adding New Features
1. Create a new class in `src/main/features/`
2. Implement your feature logic
3. Add intent detection in `NLPProcessor.java`
4. Add command handling in `BotEngine.java`
5. Update help text in `ResponseGenerator.java`

### Modifying NLP
Edit `src/main/utils/NLPProcessor.java` to:
- Add new intent keywords
- Improve pattern matching
- Enhance entity extraction

## 🐛 Troubleshooting

### Compilation Errors
- Ensure JDK 11+ is installed: `java -version`
- Check JAVA_HOME environment variable
- Verify all source files are present

### Runtime Issues
- Make sure the project is compiled before running
- Check that the `data/` directory has write permissions
- For GUI mode, ensure display is available (X11 for Linux)

## 📝 Future Enhancements

- [ ] Integration with real weather APIs
- [ ] Integration with real search engines
- [ ] Voice input/output support
- [ ] Machine learning-based NLP
- [ ] Multi-language support
- [ ] Plugin system for extensions
- [ ] Cloud synchronization
- [ ] Mobile app version

## 👨‍💻 Development

### Technology Stack
- **Language**: Java 11+
- **GUI Framework**: Swing
- **Architecture**: Modular, object-oriented design
- **NLP**: Pattern matching and keyword analysis

### Design Patterns Used
- **Singleton**: BotEngine instance management
- **Strategy**: Different feature implementations
- **Observer**: GUI event handling
- **Factory**: Response generation

## 📄 License

This project is open source and available for educational purposes.

## 🤝 Contributing

Contributions are welcome! Feel free to:
- Report bugs
- Suggest new features
- Submit pull requests
- Improve documentation

## 📧 Support

For issues or questions:
1. Check the troubleshooting section
2. Review the help menu (`help` command)
3. Examine the source code documentation

## 🎉 Acknowledgments

Built with ❤️ using Java and modern software engineering practices.

---

**Version**: 1.0  
**Last Updated**: November 2024  
**Status**: Active Development
