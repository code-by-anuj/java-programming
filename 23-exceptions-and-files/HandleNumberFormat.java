import java.util.Scanner;

public class HandleNumberFormat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number as text: ");
        String value = scanner.nextLine();

        try {
            double number = Double.parseDouble(value);
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("The entered text is not a valid number.");
        }

        scanner.close();
    }
}