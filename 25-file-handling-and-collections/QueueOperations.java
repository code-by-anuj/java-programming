import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<String> queue = new LinkedList<>();

        System.out.print("How many names? ");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name: ");
            queue.offer(scanner.nextLine());
        }

        System.out.println("Queue: " + queue);
        if (!queue.isEmpty()) {
            System.out.println("Front: " + queue.peek());
            System.out.println("Removed: " + queue.poll());
        }
        System.out.println("Queue after operation: " + queue);
    }
}