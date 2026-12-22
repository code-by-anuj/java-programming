import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new LinkedList<>();
        int count = sc.nextInt();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            queue.offer(sc.nextInt());
        }
        System.out.println("Queue: " + queue);
        if (!queue.isEmpty()) {
            System.out.println("Front element: " + queue.peek());
            System.out.println("Removed element: " + queue.poll());
        } else {
            System.out.println("Queue is empty");
        }
        System.out.println("Queue after operation: " + queue);
        sc.close();
    }
}