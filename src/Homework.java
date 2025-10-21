//// Name: Mavis Phaphol Mallory Phaphol
//// Class: CS 3305/Section 03
//// Term: 2025 Spring
//// Instructor: Umama Tasnim
import java.util.*;

public class Homework {/*
    public static void main(String[] args) {
        String equation = "A - B - C / D * ((E + ((F - G) / H)) * I) / J";
        StringBuilder postFix = new StringBuilder();
        Stack<Character> evaluation = new Stack<>();
        for (char currentCharacter : equation.replace(" ", "").toCharArray()) {
            if (Character.isLetter(currentCharacter)) { // Handle operands
                postFix.append(currentCharacter); // Append operand directly
            } else if (currentCharacter == '(') {
                evaluation.push(currentCharacter); // Push '(' onto the stack
            } else if (currentCharacter == ')') {
                // Pop from the stack until '(' is found
                while (!evaluation.isEmpty() && evaluation.peek() != '(') {
                    postFix.append(evaluation.pop()); // Append operators to output
                }
                if (!evaluation.isEmpty() && evaluation.peek() == '(') {
                    evaluation.pop(); // Pop the '('
                }
            } else { // Current character is an operator
                int currentOrder; // Determine precedence
                switch (currentCharacter) {
                    case '+':
                    case '-':
                        currentOrder = 1; // Lower precedence
                        break;
                    case '*':
                    case '/':
                        currentOrder = 2; // Higher precedence
                        break;
                    default:
                        currentOrder = -1; // Invalid operator
                        continue; // Skip to the next character
                }
                while (!evaluation.isEmpty() && evaluation.peek() != '(') {
                    char topOperator = evaluation.peek();
                    int topOrder;
                    switch (topOperator) {
                        case '+':
                        case '-':
                            topOrder = 1; // Lower precedence
                            break;
                        case '*':
                        case '/':
                            topOrder = 2; // Higher precedence
                            break;
                        default:
                            topOrder = -1; // Invalid operator
                    }
                    if (currentOrder <= topOrder) {
                        postFix.append(evaluation.pop()); // Append operator to output
                    } else {
                        break; // Current operator has higher precedence, stop popping
                    }
                }
                evaluation.push(currentCharacter);
            }
        }
        while (!evaluation.isEmpty()) {
            postFix.append(evaluation.pop()); // Append remaining operators to output
        }
        System.out.println(postFix); // Output the final postfix expression
        // start with fixed values
        Stack<Integer>numerical = new Stack<Integer>();
        for (char currentChar : postFix.toString().toCharArray()) {
            if (Character.isLetter(currentChar)) {
                switch ((currentChar)) {
                    case 'A':
                        numerical.push(10);
                        break;
                    case 'B':
                        numerical.push(1);
                        break;
                    case 'C':
                        numerical.push(8);
                        break;
                    case 'D':
                        numerical.push(2);
                        break;
                    case 'E':
                        numerical.push(4);
                        break;
                    case 'F':
                        numerical.push(4);
                        break;
                    case 'G':
                        numerical.push(2);
                        break;
                    case 'H':
                        numerical.push(2);
                        break;
                    case 'I':
                        numerical.push(6);
                        break;
                    case 'J':
                        numerical.push(5);
                        break;
                    }
                } else {
                    int right = numerical.pop();
                    int left = numerical.pop();
                    int total = 0;
                    switch (currentChar) {
                        case '+':
                            total = left + right;
                            break;
                        case '-':
                            total = left - right;
                            break;
                        case '*':
                            total = left * right;
                            break;
                        case '/':
                            total = left / right;
                            break;
                    }
                    numerical.push(total);
                }
            }
            //numerical check
            int results = numerical.pop();
            System.out.println(results);
    }
*/}
