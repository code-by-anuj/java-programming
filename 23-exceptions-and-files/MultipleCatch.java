import java.util.Scanner;

public class MultipleCatch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = Integer.parseInt(scanner.nextLine());

            int[] values = {10, 20, 30};

            System.out.print("Enter an array index (0 to 2): ");
            int index = Integer.parseInt(scanner.nextLine());

            System.out.println("Value: " + values[index]);
            System.out.println("100 divided by your number: " + (100 / number));
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("The selected index is outside the array.");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed.");
        }

        scanner.close();
    }
}