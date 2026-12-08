
package quizmaker;

import java.util.Scanner;

public class InputHelper {

    // Get a valid menu choice
    public static int getInteger(
            Scanner input, String message, int min, int max) {

        int choice = 0;
        boolean valid = false;

        while (!valid) {

            System.out.print(message);

            String answer = input.nextLine();

            try {
                choice = Integer.parseInt(answer);

                if (choice >= min && choice <= max) {
                    valid = true;
                } else {
                    System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }

        return choice;
    }

    // Get difficulty level
    public static String getDifficulty(Scanner input) {

        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        int choice = getInteger(
                input, "Select difficulty: ", 1, 3
        );

        if (choice == 1) {
            return "Easy";
        } else if (choice == 2) {
            return "Medium";
        } else {
            return "Hard";
        }
    }

    // Get answer from A to D
    public static char getAnswer(Scanner input) {

        char answer = ' ';

        while (answer == ' ') {

            System.out.print("Enter your answer (A-D): ");

            String text = input.nextLine().toUpperCase();

            if (text.length() == 1) {

                char choice = text.charAt(0);

                if (choice == 'A' || choice == 'B'
                        || choice == 'C' || choice == 'D') {

                    answer = choice;

                } else {
                    System.out.println("Invalid answer. Try again.");
                }

            } else {
                System.out.println("Please enter only one letter.");
            }
        }

        return answer;
    }
}
