import java.util.Scanner;

public class StringCompression {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        StringBuilder compressed = new StringBuilder();
        int i = 0;

        while (i < str.length()) {
            char ch = str.charAt(i);
            int count = 1;

            while (i + count < str.length() && str.charAt(i + count) == ch) {
                count++;
            }

            compressed.append(ch).append(count);
            i += count;
        }

        System.out.println("Compressed string: " + compressed);

        sc.close();
    }
}
