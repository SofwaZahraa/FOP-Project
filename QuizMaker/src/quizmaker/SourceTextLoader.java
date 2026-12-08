
package quizmaker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SourceTextLoader {

    // Load learning material from a text file
    public static String loadText(String fileName)
            throws IOException {

        Path file = Path.of(fileName);

        // Check whether the file exists
        if (!Files.exists(file)) {
            throw new IOException("File not found.");
        }

        // Use the existing UserInput class
        String content = UserInput.readTextFile(file);

        // Check whether the file is empty
        if (content.trim().isEmpty()) {
            throw new IOException("The file is empty.");
        }

        return content;
    }
}
