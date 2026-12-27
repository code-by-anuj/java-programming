import java.util.Scanner;

public class IntegerToString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        String text = String.valueOf(number);

        System.out.println("String value: " + text);
        System.out.println("Length: " + text.length());

        scanner.close();
    }
}