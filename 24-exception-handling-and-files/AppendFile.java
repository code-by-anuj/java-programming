import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class AppendFile {
    public static void main(String[] args) {
        Path path = Path.of("notes.txt");
        String content = System.lineSeparator() + "This line was appended.";

        try {
            Files.writeString(path, content, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("Data appended successfully.");
        } catch (IOException e) {
            System.out.println("Unable to append data: " + e.getMessage());
        }
    }
}