import java.util.Scanner;
import java.util.Stack;

public class PostfixEvaluation {
    public static int evaluate(String expression) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (token.matches("-?\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression.");
                }
                int right = stack.pop();
                int left = stack.pop();

                switch (token) {
                    case "+":
                        stack.push(left + right);
                        break;
                    case "-":
                        stack.push(left - right);
                        break;
                    case "*":
                        stack.push(left * right);
                        break;
                    case "/":
                        if (right == 0) {
                            throw new ArithmeticException("Division by zero.");
                        }
                        stack.push(left / right);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown token: " + token);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression.");
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a space-separated postfix expression: ");
        String expression = sc.nextLine();

        try {
            System.out.println("Result: " + evaluate(expression));
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}