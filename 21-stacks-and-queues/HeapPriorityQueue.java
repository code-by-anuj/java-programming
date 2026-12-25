import java.util.PriorityQueue;
import java.util.Scanner;

public class HeapPriorityQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        int choice;

        do {
            System.out.println("\n1.Insert  2.Remove highest-priority item  3.Peek  4.Display  0.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Value: ");
                    int value = sc.nextInt();
                    queue.offer(value);
                    System.out.println(value + " inserted.");
                    break;
                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("Priority queue is empty.");
                    } else {
                        System.out.println("Removed: " + queue.poll());
                    }
                    break;
                case 3:
                    if (queue.isEmpty()) {
                        System.out.println("Priority queue is empty.");
                    } else {
                        System.out.println("Highest priority: " + queue.peek());
                    }
                    break;
                case 4:
                    if (queue.isEmpty()) {
                        System.out.println("Priority queue is empty.");
                    } else {
                        System.out.println("Heap elements: " + queue);
                    }
                    break;
                case 0:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}