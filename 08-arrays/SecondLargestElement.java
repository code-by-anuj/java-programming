import java.util.Scanner;

public class SecondLargestElement {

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

        int max = arr[0];
        int smax = arr[0];
        for (int j = 1; j < n; j++) {
            if (arr[j] > max) {
                smax = max;
                max = arr[j];
            } else if (arr[j] < max && (arr[j] > smax || smax == max)) {
                smax = arr[j];
            }
        }
        if (max == smax) {
            System.out.println("No Second Largest Element");
        } else {
            System.out.println("Maximum: " + max);
            System.out.println("Second Largest: " + smax);
        }

        sc.close();
    }
}
