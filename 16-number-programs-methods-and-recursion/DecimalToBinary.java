import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            String binary = "";

            do {
                binary = (n % 2) + binary;
                n /= 2;
            } while (n != 0);

            System.out.println("Binary: " + binary);
        }

        sc.close();
    }
}
