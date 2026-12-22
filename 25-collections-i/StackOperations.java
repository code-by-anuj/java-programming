import java.util.Scanner;
import java.util.Stack;

public class StackOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        int count = sc.nextInt();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            stack.push(sc.nextInt());
        }
        System.out.println("Stack: " + stack);
        if (!stack.isEmpty()) {
            System.out.println("Top element: " + stack.peek());
            System.out.println("Removed element: " + stack.pop());
        } else {
            System.out.println("Stack is empty");
        }
        System.out.println("Stack after operation: " + stack);
        sc.close();
    }
}