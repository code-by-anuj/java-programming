import java.util.Scanner;

public class RemoveArrayDuplicates {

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

        int count = 0;
        for (int i = 0; i < n; i++) {
            boolean found = false;
            for (int j = 0; j < count; j++) {
                if (arr[j] == arr[i]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                arr[count++] = arr[i];
            }
        }
        System.out.print("Array without duplicates: ");
        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
