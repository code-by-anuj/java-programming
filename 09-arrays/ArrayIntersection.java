import java.util.Scanner;

public class ArrayIntersection {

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

        System.out.print("Common elements: ");

        for (int i = 0; i < n; i++) {
            boolean repeated = false;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    repeated = true;
                    break;
                }
            }

            if (!repeated) {
                for (int j = 0; j < m; j++) {
                    if (a[i] == b[j]) {
                        System.out.print(a[i] + " ");
                        break;
                    }
                }
            }
        }

        sc.close();
    }
}
