import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CreateFile {
    public static void main(String[] args) {
        Path path = Path.of("notes.txt");

        try {
            if (Files.createFile(path) != null) {
                System.out.println("File created: " + path.toAbsolutePath());
            }
        } catch (java.nio.file.FileAlreadyExistsException e) {
            System.out.println("The file already exists.");
        } catch (IOException e) {
            System.out.println("Unable to create file: " + e.getMessage());
        }
    }
}