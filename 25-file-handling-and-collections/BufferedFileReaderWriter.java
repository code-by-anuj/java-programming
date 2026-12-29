import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BufferedFileReaderWriter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a line to save: ");
        String text = scanner.nextLine();
        System.out.print("Enter file path: ");
        String path = scanner.nextLine();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write(text);
            writer.newLine();
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Writing error: " + e.getMessage());
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Reading error: " + e.getMessage());
        }
    }
}