import java.util.Scanner;

public class ReverseEachWord {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < sentence.length()) {
            if (Character.isWhitespace(sentence.charAt(i))) {
                result.append(sentence.charAt(i));
                i++;
            } else {
                int start = i;
                while (i < sentence.length() && !Character.isWhitespace(sentence.charAt(i))) {
                    i++;
                }
                result.append(new StringBuilder(sentence.substring(start, i)).reverse());
            }
        }

        System.out.println("Reversed words: " + result);

        sc.close();
    }
}
