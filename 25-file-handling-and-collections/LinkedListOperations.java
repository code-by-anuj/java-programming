import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<String> names = new LinkedList<>();

        System.out.print("How many names? ");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name: ");
            names.add(scanner.nextLine());
        }

        System.out.println("LinkedList: " + names);
        if (!names.isEmpty()) {
            System.out.println("First: " + names.getFirst());
            System.out.println("Last: " + names.getLast());
            names.removeFirst();
            System.out.println("After removing first: " + names);
        }
    }
}