import java.util.Scanner;

public class SpyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
        } else {
            int sum = 0;
            long product = 1;

            while (n != 0) {
                int digit = n % 10;
                sum = sum + digit;
                product = product * digit;
                n = n / 10;
            }

            if (sum == product) {
                System.out.println("Spy number");
            } else {
                System.out.println("Not a spy number");
            }
        }

        sc.close();
    }
}
