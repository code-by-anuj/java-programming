import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileReaderWriter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text to write: ");
        String text = scanner.nextLine();
        System.out.print("Enter file path: ");
        String path = scanner.nextLine();

        try (FileWriter writer = new FileWriter(path)) {
            writer.write(text);
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("Writing error: " + e.getMessage());
            return;
        }

        try (FileReader reader = new FileReader(path)) {
            int character;
            System.out.println("File contents:");
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Reading error: " + e.getMessage());
        }
    }
}