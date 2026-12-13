import java.util.Scanner;

public class ThirdLargestElement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long max = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int value = arr[i];

            if (value > max) {
                third = second;
                second = max;
                max = value;
            } else if (value < max && value > second) {
                third = second;
                second = value;
            } else if (value < second && value > third) {
                third = value;
            }
        }

        if (third == Long.MIN_VALUE) {
            System.out.println("No Third Largest Element");
        } else {
            System.out.println("Third Largest: " + third);
        }

        sc.close();
    }
}
