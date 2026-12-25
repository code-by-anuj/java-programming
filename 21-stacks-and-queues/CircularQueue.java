import java.util.Scanner;

public class CircularQueue {
    private int[] queue;
    private int front;
    private int rear;
    private int size;

    public CircularQueue(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int value) {
        if (size == queue.length) {
            System.out.println("Queue is full.");
            return;
        }
        rear = (rear + 1) % queue.length;
        queue[rear] = value;
        size++;
        System.out.println(value + " inserted.");
    }

    public void dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Removed: " + queue[front]);
        front = (front + 1) % queue.length;
        size--;
        if (size == 0) {
            front = 0;
            rear = -1;
        }
    }

    public void peek() {
        if (size == 0) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Front: " + queue[front]);
        }
    }

    public void display() {
        if (size == 0) {
            System.out.println("Queue is empty.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % queue.length] + " ");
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

        CircularQueue queue = new CircularQueue(capacity);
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