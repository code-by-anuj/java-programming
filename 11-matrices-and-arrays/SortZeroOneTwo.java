import java.util.Scanner;

public class SortZeroOneTwo {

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
        int zeros = 0;
        int ones = 0;
        int twos = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                zeros++;
            } else if (arr[i] == 1) {
                ones++;
            } else if (arr[i] == 2) {
                twos++;
            } else {
                System.out.println("Only 0, 1 and 2 are allowed");
                sc.close();
                return;
            }
        }

        int index = 0;
        for (int i = 0; i < zeros; i++) {
            arr[index++] = 0;
        }
        for (int i = 0; i < ones; i++) {
            arr[index++] = 1;
        }
        for (int i = 0; i < twos; i++) {
            arr[index++] = 2;
        }

        System.out.print("Sorted array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}
