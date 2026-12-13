import java.util.Scanner;

public class MergeArrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();
        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        if (n < 0 || m < 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int[] a = new int[n];
        int[] b = new int[m];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter second array elements:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] merged = new int[n + m];

        for (int i = 0; i < n; i++) {
            merged[i] = a[i];
        }

        for (int i = 0; i < m; i++) {
            merged[n + i] = b[i];
        }

        System.out.print("Merged array: ");
        for (int i = 0; i < merged.length; i++) {
            System.out.print(merged[i] + " ");
        }

        sc.close();
    }
}
