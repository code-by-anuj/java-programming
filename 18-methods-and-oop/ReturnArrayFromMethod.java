import java.util.Scanner;

public class ReturnArrayFromMethod {
    public static int[] readArray(Scanner sc) {
        System.out.print("Enter number of elements: ");
        int size = sc.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " elements:");

        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        return numbers;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = readArray(sc);

        System.out.println("Array elements:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }

        sc.close();
    }
}