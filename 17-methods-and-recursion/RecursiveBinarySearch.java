import java.util.Scanner;

public class RecursiveBinarySearch {
    static int search(int[] values, int left, int right, int target) {
        if (left > right) return -1;
        int middle = left + (right - left) / 2;
        if (values[middle] == target) return middle;
        if (target < values[middle]) return search(values, left, middle - 1, target);
        return search(values, middle + 1, right, target);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        int target = sc.nextInt();
        int index = search(values, 0, n - 1, target);
        System.out.println(index == -1 ? "Element not found" : "Element found at index: " + index);
        sc.close();
    }
}