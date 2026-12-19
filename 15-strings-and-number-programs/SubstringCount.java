import java.util.Scanner;

public class SubstringCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.print("Enter a substring: ");
        String sub = sc.nextLine();

        if (sub.isEmpty()) {
            System.out.println("Enter a non-empty substring");
        } else {
            int count = 0;

            for (int i = 0; i <= text.length() - sub.length(); i++) {
                if (text.startsWith(sub, i)) {
                    count++;
                }
            }

            System.out.println("Occurrences (including overlaps): " + count);
        }

        sc.close();
    }
}
