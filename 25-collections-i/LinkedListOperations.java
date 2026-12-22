import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> values = new LinkedList<>();
        int count = sc.nextInt();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            values.add(sc.nextInt());
        }
        if (!values.isEmpty()) {
            values.addFirst(sc.nextInt());
            values.addLast(sc.nextInt());
            values.removeFirst();
        }
        System.out.println("LinkedList: " + values);
        System.out.println("First element: " + (values.isEmpty() ? "List is empty" : values.getFirst()));
        System.out.println("Last element: " + (values.isEmpty() ? "List is empty" : values.getLast()));
        sc.close();
    }
}