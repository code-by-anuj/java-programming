import java.util.Scanner;

public class ArrayUnion {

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

        int[] union = new int[n + m];
        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (union[j] == a[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                union[count] = a[i];
                count++;
            }
        }

        for (int i = 0; i < m; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (union[j] == b[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                union[count] = b[i];
                count++;
            }
        }

        System.out.print("Union: ");
        for (int i = 0; i < count; i++) {
            System.out.print(union[i] + " ");
        }

        sc.close();
    }
}
