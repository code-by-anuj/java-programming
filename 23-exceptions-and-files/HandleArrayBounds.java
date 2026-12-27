import java.util.Scanner;

public class HandleArrayBounds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Enter an array index (0 to 4): ");
        int index = scanner.nextInt();

        try {
            System.out.println("Value: " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index is outside the array bounds.");
        }

        scanner.close();
    }
}