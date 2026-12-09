import java.util.Scanner;

public class PerfectNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        long sum = 0;

        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }

        if (n > 0 && n == sum) {
            System.out.println("Number is Perfect");
        } else {
            System.out.println("Number is Not Perfect");
        }

        sc.close();
    }
}
