package main.ui;

import main.core.BotEngine;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AssistantGUI extends JFrame {
    private BotEngine botEngine;
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;
    private JScrollPane scrollPane;
    
    public AssistantGUI() {
        botEngine = new BotEngine();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("AI Assistant Bot v1.0");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout(10, 10));
        
        JPanel topPanel = createTopPanel();
        add(topPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = createCenterPanel();
        add(centerPanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = createBottomPanel();
        add(bottomPanel, BorderLayout.SOUTH);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                botEngine.shutdown();
            }
        });
        
        displayWelcomeMessage();
    }
    
    private JPanel createTopPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(41, 128, 185));
        panel.setPreferredSize(new Dimension(800, 80));
        panel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("🤖 AI Assistant Bot", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Your Personal AI-Powered Assistant", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(new Color(41, 128, 185));
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        panel.add(textPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBackground(new Color(44, 62, 80));
        chatArea.setForeground(new Color(236, 240, 241));
        chatArea.setCaretColor(Color.WHITE);
        
        scrollPane = new JScrollPane(chatArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        JPanel inputPanel = new JPanel(new BorderLayout(5, 0));
        
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.addActionListener(e -> sendMessage());
        
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.BOLD, 14));
        sendButton.setBackground(new Color(46, 204, 113));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.addActionListener(e -> sendMessage());
        
        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setBackground(new Color(231, 76, 60));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> clearChat());
        
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        
        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(clearButton, BorderLayout.EAST);
        
        return panel;
    }
    
    private void displayWelcomeMessage() {
        appendToChat("SYSTEM", "Welcome to AI Assistant Bot!");
        appendToChat("SYSTEM", "I can help you with calculations, task management, weather info, and more!");
        appendToChat("SYSTEM", "Type 'help' to see all available commands.\n");
    }
    
    private void sendMessage() {
        String userInput = inputField.getText().trim();
        
        if (userInput.isEmpty()) {
            return;
        }
        
        appendToChat("YOU", userInput);
        inputField.setText("");
        
        String response = botEngine.processInput(userInput);
        appendToChat("BOT", response);
        
        scrollToBottom();
    }
    
    private void appendToChat(String sender, String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        
        String formattedMessage;
        if (sender.equals("SYSTEM")) {
            formattedMessage = String.format("[%s] ℹ %s\n", timestamp, message);
        } else if (sender.equals("YOU")) {
            formattedMessage = String.format("\n[%s] 👤 YOU:\n%s\n", timestamp, message);
        } else {
            formattedMessage = String.format("\n[%s] 🤖 BOT:\n%s\n", timestamp, message);
        }
        
        chatArea.append(formattedMessage);
    }
    
    private void clearChat() {
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to clear the chat history?",
            "Clear Chat",
            JOptionPane.YES_NO_OPTION
        );
        
        if (result == JOptionPane.YES_OPTION) {
            chatArea.setText("");
            displayWelcomeMessage();
        }
    }
    
    private void scrollToBottom() {
        SwingUtilities.invokeLater(() -> {
            JScrollBar vertical = scrollPane.getVerticalScrollBar();
            vertical.setValue(vertical.getMaximum());
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            AssistantGUI gui = new AssistantGUI();
            gui.setVisible(true);
        });
    }
}
