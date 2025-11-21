package main.features;

import java.util.Stack;
import java.util.regex.Pattern;

public class Calculator {
    
    public String calculate(String expression) {
        try {
            expression = expression.replaceAll("\\s+", "");
            
            if (!isValidExpression(expression)) {
                return "Invalid expression. Please use numbers and operators (+, -, *, /, ())";
            }
            
            double result = evaluateExpression(expression);
            
            if (result == (long) result) {
                return String.format("The result is: %d", (long) result);
            } else {
                return String.format("The result is: %.2f", result);
            }
            
        } catch (Exception e) {
            return "Error calculating expression: " + e.getMessage();
        }
    }
    
    private boolean isValidExpression(String expression) {
        return Pattern.matches("[0-9+\\-*/().]+", expression);
    }
    
    private double evaluateExpression(String expression) {
        return evaluate(expression.toCharArray());
    }
    
    private double evaluate(char[] tokens) {
        Stack<Double> values = new Stack<>();
        Stack<Character> operators = new Stack<>();
        
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i] == ' ') {
                continue;
            }
            
            if (tokens[i] >= '0' && tokens[i] <= '9') {
                StringBuilder sb = new StringBuilder();
                
                while (i < tokens.length && (tokens[i] >= '0' && tokens[i] <= '9' || tokens[i] == '.')) {
                    sb.append(tokens[i++]);
                }
                i--;
                
                values.push(Double.parseDouble(sb.toString()));
            } else if (tokens[i] == '(') {
                operators.push(tokens[i]);
            } else if (tokens[i] == ')') {
                while (operators.peek() != '(') {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                operators.pop();
            } else if (tokens[i] == '+' || tokens[i] == '-' || tokens[i] == '*' || tokens[i] == '/') {
                while (!operators.empty() && hasPrecedence(tokens[i], operators.peek())) {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                
                operators.push(tokens[i]);
            }
        }
        
        while (!operators.empty()) {
            values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
        }
        
        return values.pop();
    }
    
    private boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')') {
            return false;
        }
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) {
            return false;
        }
        return true;
    }
    
    private double applyOperation(char operator, double b, double a) {
        switch (operator) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return a / b;
        }
        return 0;
    }
}
