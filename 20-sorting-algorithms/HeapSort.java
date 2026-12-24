import java.util.Scanner;

public class HeapSort {
    static void heapSort(int[] numbers) {
        int n = numbers.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(numbers, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            int temp = numbers[0];
            numbers[0] = numbers[i];
            numbers[i] = temp;

            heapify(numbers, i, 0);
        }
    }

    static void heapify(int[] numbers, int size, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < size && numbers[left] > numbers[largest]) {
            largest = left;
        }

        if (right < size && numbers[right] > numbers[largest]) {
            largest = right;
        }

        if (largest != root) {
            int temp = numbers[root];
            numbers[root] = numbers[largest];
            numbers[largest] = temp;

            heapify(numbers, size, largest);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] numbers = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        heapSort(numbers);

        System.out.println("Sorted array:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        sc.close();
    }
}
