import java.util.Scanner;
import java.util.Stack;

public class InfixToPostfix {
    private static int precedence(char operator) {
        if (operator == '^') {
            return 3;
        }
        if (operator == '*' || operator == '/') {
            return 2;
        }
        if (operator == '+' || operator == '-') {
            return 1;
        }
        return -1;
    }

    public static String convert(String expression) {
        StringBuilder output = new StringBuilder();
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (Character.isLetterOrDigit(ch)) {
                output.append(ch);
            } else if (ch == '(') {
                operators.push(ch);
            } else if (ch == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    output.append(operators.pop());
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses.");
                }
                operators.pop();
            } else if (precedence(ch) > 0) {
                while (!operators.isEmpty() && operators.peek() != '('
                        && (precedence(operators.peek()) > precedence(ch)
                        || (precedence(operators.peek()) == precedence(ch) && ch != '^'))) {
                    output.append(operators.pop());
                }
                operators.push(ch);
            } else {
                throw new IllegalArgumentException("Invalid character: " + ch);
            }
        }

        while (!operators.isEmpty()) {
            char operator = operators.pop();
            if (operator == '(') {
                throw new IllegalArgumentException("Mismatched parentheses.");
            }
            output.append(operator);
        }
        return output.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an infix expression (single-letter/digit operands): ");
        String expression = sc.nextLine();

        try {
            System.out.println("Postfix expression: " + convert(expression));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}