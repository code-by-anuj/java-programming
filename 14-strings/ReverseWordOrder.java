import java.util.Scanner;

public class ReverseWordOrder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().strip();
        StringBuilder result = new StringBuilder();

        if (!sentence.isEmpty()) {
            String[] words = sentence.split("\\s+");

            for (int i = words.length - 1; i >= 0; i--) {
                result.append(words[i]);

                if (i > 0) {
                    result.append(" ");
                }
            }
        }

        System.out.println("Reversed word order: " + result);

        sc.close();
    }
}
