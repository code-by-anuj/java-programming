import java.util.Scanner;

public class RadixSort {
    static void countingSortByDigit(int[] numbers, long place) {
        int n = numbers.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int number : numbers) {
            int digit = (int) ((number / place) % 10);
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digit = (int) ((numbers[i] / place) % 10);
            output[--count[digit]] = numbers[i];
        }

        for (int i = 0; i < n; i++) {
            numbers[i] = output[i];
        }
    }

    static void radixSort(int[] numbers) {
        if (numbers.length == 0) {
            return;
        }

        int max = numbers[0];
        for (int number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException("Radix sort accepts only nonnegative integers.");
            }
            if (number > max) {
                max = number;
            }
        }

        for (long place = 1; max / place > 0; place *= 10) {
            countingSortByDigit(numbers, place);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] numbers = new int[n];

        System.out.println("Enter nonnegative integers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        try {
            radixSort(numbers);
            System.out.println("Sorted array:");
            for (int number : numbers) {
                System.out.print(number + " ");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
