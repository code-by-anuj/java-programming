import java.io.FileReader;
import java.io.IOException;

public class CheckedUncheckedExceptions {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("sample.txt")) {
            System.out.println("File opened successfully.");
        } catch (IOException e) {
            System.out.println("Checked exception: " + e.getMessage());
        }

        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception: " + e.getMessage());
        }
    }
}