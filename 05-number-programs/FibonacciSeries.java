import java.util.Scanner;

public class FibonacciSeries {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        if (n < 0 || n > 93) {
            System.out.println("Invalid Input");
            sc.close();
            return;
        }

        long a = 0;
        long b = 1;

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            long c = a + b;
            a = b;
            b = c;
        }

        sc.close();
    }
}
