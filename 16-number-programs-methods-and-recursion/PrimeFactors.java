import java.util.Scanner;

public class PrimeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
        } else if (n == 1) {
            System.out.println("No prime factors");
        } else {
            System.out.print("Prime factors: ");

            for (int i = 2; i <= n / i; i++) {
                while (n % i == 0) {
                    System.out.print(i + " ");
                    n /= i;
                }
            }

            if (n > 1) {
                System.out.print(n);
            }

            System.out.println();
        }

        sc.close();
    }
}
