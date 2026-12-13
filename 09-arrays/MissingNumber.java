import java.util.Scanner;

public class MissingNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter upper limit of range 1 to N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid range");
            sc.close();
            return;
        }

        int[] arr = new int[n - 1];
        System.out.println("Enter " + (n - 1) + " distinct elements from 1 to " + n + ":");

        long sum = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        long expected = (long) n * (n + 1L) / 2;
        System.out.println("Missing number: " + (expected - sum));

        sc.close();
    }
}
