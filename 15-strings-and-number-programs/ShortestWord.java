import java.util.Scanner;

public class ShortestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("No words found");
        } else {
            String[] words = sentence.split("\\s+");
            String shortest = words[0];

            for (int i = 1; i < words.length; i++) {
                if (words[i].length() < shortest.length()) {
                    shortest = words[i];
                }
            }

            System.out.println("Shortest word: " + shortest);
        }

        sc.close();
    }
}
