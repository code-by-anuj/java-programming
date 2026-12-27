import java.util.Scanner;

public class FinallyBlock {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            System.out.println("Square: " + (number * number));
        } catch (Exception e) {
            System.out.println("Invalid input.");
        } finally {
            System.out.println("Finally block always executes.");
            scanner.close();
        }
    }
}