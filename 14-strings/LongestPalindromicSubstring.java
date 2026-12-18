import java.util.Scanner;

public class LongestPalindromicSubstring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int start = 0;
        int maxLength = 0;

        for (int center = 0; center < str.length(); center++) {
            for (int gap = 0; gap <= 1; gap++) {
                int left = center;
                int right = center + gap;

                while (left >= 0 && right < str.length()
                        && str.charAt(left) == str.charAt(right)) {
                    int length = right - left + 1;

                    if (length > maxLength) {
                        start = left;
                        maxLength = length;
                    }

                    left--;
                    right++;
                }
            }
        }

        System.out.println("Longest palindromic substring: "
                + str.substring(start, start + maxLength));

        sc.close();
    }
}
