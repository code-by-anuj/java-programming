import java.util.Scanner;

public class AnagramCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = sc.nextLine();

        System.out.print("Enter second string: ");
        String second = sc.nextLine();

        int[] frequency = new int[Character.MAX_VALUE + 1];

        for (int i = 0; i < first.length(); i++) {
            char ch = Character.toLowerCase(first.charAt(i));
            if (!Character.isWhitespace(ch)) {
                frequency[ch]++;
            }
        }

        for (int i = 0; i < second.length(); i++) {
            char ch = Character.toLowerCase(second.charAt(i));
            if (!Character.isWhitespace(ch)) {
                frequency[ch]--;
            }
        }

        boolean anagram = true;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] != 0) {
                anagram = false;
                break;
            }
        }

        if (anagram) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not anagrams");
        }

        sc.close();
    }
}
