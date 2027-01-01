import java.util.PriorityQueue;

public class PriorityQueueOperations {
    public static void main(String[] args) {
        PriorityQueue<Integer> numbers = new PriorityQueue<>();

        numbers.offer(40);
        numbers.offer(10);
        numbers.offer(30);
        numbers.offer(20);

        System.out.println("Priority queue: " + numbers);
        System.out.println("Smallest element: " + numbers.peek());

        System.out.println("Removing elements in priority order:");
        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }
    }
}