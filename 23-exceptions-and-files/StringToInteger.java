import java.util.Scanner;

public class StringToInteger {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String value = scanner.nextLine();

        try {
            int number = Integer.parseInt(value);
            System.out.println("Integer value: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer.");
        }

        scanner.close();
    }
}