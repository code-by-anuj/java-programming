import java.util.Scanner;

public class CountingSort {
    static void countingSort(int[] numbers) {
        if (numbers.length == 0) {
            return;
        }

        int min = numbers[0];
        int max = numbers[0];

        for (int number : numbers) {
            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
        }

        int[] count = new int[max - min + 1];

        for (int number : numbers) {
            count[number - min]++;
        }

        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                numbers[index++] = i + min;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] numbers = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        countingSort(numbers);

        System.out.println("Sorted array:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        sc.close();
    }
}
