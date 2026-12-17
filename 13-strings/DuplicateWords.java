import java.util.Scanner;

public class DuplicateWords {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().strip().toLowerCase(java.util.Locale.ROOT);
        boolean found = false;

        if (!sentence.isEmpty()) {
            String[] words = sentence.split("(?U)\\s+");

            for (int i = 0; i < words.length; i++) {
                boolean alreadyChecked = false;
                for (int j = 0; j < i; j++) {
                    if (words[i].equals(words[j])) {
                        alreadyChecked = true;
                        break;
                    }
                }

                if (alreadyChecked) {
                    continue;
                }

                for (int j = i + 1; j < words.length; j++) {
                    if (words[i].equals(words[j])) {
                        if (!found) {
                            System.out.print("Duplicate words: ");
                        }
                        System.out.print(words[i] + " ");
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No duplicate words");
        } else {
            System.out.println();
        }

        sc.close();
    }
}
