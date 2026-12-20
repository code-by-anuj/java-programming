import java.util.Scanner;

public class RecursiveFibonacci {
    static void fibonacci(int n, long a, long b) {
        if (n == 0) {
            return;
        }

        System.out.print(a);

        if (n == 2) {
            System.out.print(" " + b);
        } else if (n > 2) {
            System.out.print(" ");
            fibonacci(n - 1, b, a + b);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms (0 to 93): ");
        int n = sc.nextInt();

        if (n < 0 || n > 93) {
            System.out.println("Invalid input");
        } else if (n == 0) {
            System.out.println("No terms");
        } else {
            System.out.print("Fibonacci series: ");
            fibonacci(n, 0, 1);
            System.out.println();
        }

        sc.close();
    }
}
