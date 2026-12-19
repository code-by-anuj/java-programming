import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
        } else {
            int temp = n;
            int sum = 0;

            while (temp != 0) {
                sum = sum + temp % 10;
                temp = temp / 10;
            }

            if (n % sum == 0) {
                System.out.println("Harshad number");
            } else {
                System.out.println("Not a Harshad number");
            }
        }

        sc.close();
    }
}
