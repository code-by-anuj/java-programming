import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            long square = (long) n * n;
            long sum = 0;

            while (square != 0) {
                sum = sum + square % 10;
                square = square / 10;
            }

            if (sum == n) {
                System.out.println("Neon number");
            } else {
                System.out.println("Not a neon number");
            }
        }

        sc.close();
    }
}
