/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class UserInput {
    public static String readTextFile(Path file)
            throws IOException {

        return Files.readString(file);
    }
}
