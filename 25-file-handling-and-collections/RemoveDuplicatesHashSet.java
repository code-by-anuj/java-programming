import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicatesHashSet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashSet<Integer> numbers = new HashSet<>();

        System.out.print("How many integers? ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter integer: ");
            numbers.add(scanner.nextInt());
        }

        System.out.println("Unique elements: " + numbers);
    }
}