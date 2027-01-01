import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapCharacterFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        Map<Character, Integer> frequency = new HashMap<>();

        for (char character : input.toCharArray()) {
            if (!Character.isWhitespace(character)) {
                frequency.put(character, frequency.getOrDefault(character, 0) + 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        scanner.close();
    }
}