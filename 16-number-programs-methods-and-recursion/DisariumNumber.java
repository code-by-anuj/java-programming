import java.util.Scanner;

public class DisariumNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            int temp = n;
            int count = 0;

            do {
                count++;
                temp /= 10;
            } while (temp != 0);

            temp = n;
            long sum = 0;

            while (count > 0) {
                int digit = temp % 10;
                long power = 1;

                for (int i = 1; i <= count; i++) {
                    power *= digit;
                }

                sum += power;
                temp /= 10;
                count--;
            }

            if (sum == n) {
                System.out.println("Disarium number");
            } else {
                System.out.println("Not a Disarium number");
            }
        }

        sc.close();
    }
}
