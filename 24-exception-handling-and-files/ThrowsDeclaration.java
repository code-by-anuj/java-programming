import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ThrowsDeclaration {
    static String readFirstLine(Path path) throws IOException {
        return Files.readAllLines(path).get(0);
    }

    public static void main(String[] args) {
        Path path = Path.of("sample.txt");

        try {
            System.out.println(readFirstLine(path));
        } catch (IOException e) {
            System.out.println("Unable to read the file: " + e.getMessage());
        }
    }
}