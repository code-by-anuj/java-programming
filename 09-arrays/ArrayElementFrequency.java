import java.util.Scanner;

public class ArrayElementFrequency {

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

        for (int i = 0; i < n; i++) {
            boolean counted = false;

            for (int j = 0; j < i; j++) {
                if (arr[j] == arr[i]) {
                    counted = true;
                    break;
                }
            }

            if (!counted) {
                int count = 0;

                for (int j = 0; j < n; j++) {
                    if (arr[j] == arr[i]) {
                        count++;
                    }
                }

                System.out.println(arr[i] + ": " + count);
            }
        }

        sc.close();
    }
}
