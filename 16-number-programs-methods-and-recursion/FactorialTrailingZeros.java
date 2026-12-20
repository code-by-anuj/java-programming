import java.util.Scanner;

public class FactorialTrailingZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            int count = 0;

            while (n >= 5) {
                n /= 5;
                count += n;
            }

            System.out.println("Trailing zeros: " + count);
        }

        sc.close();
    }
}
