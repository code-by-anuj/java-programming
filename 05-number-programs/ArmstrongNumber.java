import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int temp = n;
        int count = 0;
        long sum = 0;

        while (temp != 0) {
            temp = temp / 10;
            count++;
        }

        while (n != 0) {

            int digit = n % 10;
            long power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;
            n = n / 10;
        }

        if (original >= 0 && sum == original) {
            System.out.println("Number is Armstrong");
        } else {
            System.out.println("Number is Not Armstrong");
        }

        sc.close();
    }
}
