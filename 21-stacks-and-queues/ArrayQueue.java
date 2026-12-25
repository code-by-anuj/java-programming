import java.util.Scanner;

public class ArrayQueue {
    private int[] queue;
    private int front;
    private int rear;

    public ArrayQueue(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = -1;
    }

    public void enqueue(int value) {
        if (rear == queue.length - 1) {
            System.out.println("Queue is full.");
            return;
        }
        queue[++rear] = value;
        System.out.println(value + " inserted.");
    }

    public void dequeue() {
        if (front > rear) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Removed: " + queue[front++]);
        if (front > rear) {
            front = 0;
            rear = -1;
        }
    }

    public void peek() {
        if (front > rear) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Front: " + queue[front]);
        }
    }

    public void display() {
        if (front > rear) {
            System.out.println("Queue is empty.");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter queue capacity: ");
        int capacity = sc.nextInt();
        if (capacity <= 0) {
            System.out.println("Capacity must be positive.");
            sc.close();
            return;
        }

        ArrayQueue queue = new ArrayQueue(capacity);
        int choice;
        do {
            System.out.println("\n1.Enqueue  2.Dequeue  3.Peek  4.Display  0.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Value: ");
                    queue.enqueue(sc.nextInt());
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.peek();
                    break;
                case 4:
                    queue.display();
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