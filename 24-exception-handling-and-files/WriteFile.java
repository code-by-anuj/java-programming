import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WriteFile {
    public static void main(String[] args) {
        Path path = Path.of("notes.txt");
        String content = "Java file handling example.\nWriting text into a file.";

        try {
            Files.writeString(path, content);
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("Unable to write file: " + e.getMessage());
        }
    }
}