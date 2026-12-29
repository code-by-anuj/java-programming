import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class FileByteStreams {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter source file path: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination file path: ");
        String destination = scanner.nextLine();

        try (FileInputStream input = new FileInputStream(source);
             FileOutputStream output = new FileOutputStream(destination)) {
            int data;
            while ((data = input.read()) != -1) {
                output.write(data);
            }
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
    }
}