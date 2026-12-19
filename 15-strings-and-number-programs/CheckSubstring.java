import java.util.Scanner;

public class CheckSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.print("Enter a substring: ");
        String sub = sc.nextLine();

        if (text.contains(sub)) {
            System.out.println("Substring found");
        } else {
            System.out.println("Substring not found");
        }

        sc.close();
    }
}
