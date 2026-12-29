import java.util.Scanner;
import java.util.Stack;

public class StackOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.print("How many integers? ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter integer: ");
            stack.push(scanner.nextInt());
        }

        System.out.println("Stack: " + stack);
        if (!stack.isEmpty()) {
            System.out.println("Top element: " + stack.peek());
            System.out.println("Removed: " + stack.pop());
        }
        System.out.println("Stack after operation: " + stack);
    }
}