import java.util.Scanner;

public class CheckDigitsOnly {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        boolean digitsOnly = !str.isEmpty();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch < '0' || ch > '9') {
                digitsOnly = false;
                break;
            }
        }

        if (digitsOnly) {
            System.out.println("String contains only digits");
        } else {
            System.out.println("String does not contain only digits");
        }

        sc.close();
    }
}
