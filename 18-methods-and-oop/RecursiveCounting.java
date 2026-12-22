import java.util.Scanner;

public class RecursiveCounting {
    public static void printNumbers(int number) {
        if (number < 1) {
            return;
        }

        printNumbers(number - 1);
        System.out.print(number + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the limit: ");
        int limit = sc.nextInt();

        if (limit < 1) {
            System.out.println("Please enter a positive number.");
        } else {
            System.out.println("Numbers from 1 to " + limit + ":");
            printNumbers(limit);
        }

        sc.close();
    }
}