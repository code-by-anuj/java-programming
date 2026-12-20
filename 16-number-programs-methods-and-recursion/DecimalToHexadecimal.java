import java.util.Scanner;

public class DecimalToHexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            String digits = "0123456789ABCDEF";
            String hex = "";

            do {
                hex = digits.charAt(n % 16) + hex;
                n /= 16;
            } while (n != 0);

            System.out.println("Hexadecimal: " + hex);
        }

        sc.close();
    }
}
