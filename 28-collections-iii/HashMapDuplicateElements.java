import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapDuplicateElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int size = scanner.nextInt();

        Map<Integer, Integer> frequency = new HashMap<>();

        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            int number = scanner.nextInt();
            frequency.put(number, frequency.getOrDefault(number, 0) + 1);
        }

        System.out.println("Duplicate elements:");
        boolean found = false;
        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No duplicates found");
        }

        scanner.close();
    }
}