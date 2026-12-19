import java.util.Scanner;

public class PangramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();
        boolean[] letters = new boolean[26];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (ch >= 'a' && ch <= 'z' && !letters[ch - 'a']) {
                letters[ch - 'a'] = true;
                count++;
            }
        }

        if (count == 26) {
            System.out.println("Pangram");
        } else {
            System.out.println("Not a pangram");
        }

        sc.close();
    }
}
