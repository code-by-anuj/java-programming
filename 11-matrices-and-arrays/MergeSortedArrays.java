import java.util.Scanner;

public class MergeSortedArrays {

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
        System.out.println("Enter first array in ascending order:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter second array in ascending order:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] merged = new int[n + m];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                merged[k++] = a[i++];
            } else {
                merged[k++] = b[j++];
            }
        }

        while (i < n) {
            merged[k++] = a[i++];
        }
        while (j < m) {
            merged[k++] = b[j++];
        }

        System.out.print("Merged array: ");
        for (int p = 0; p < merged.length; p++) {
            System.out.print(merged[p] + " ");
        }
        System.out.println();

        sc.close();
    }
}
