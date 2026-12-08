
package quizmaker;

public class QuizResults {

    // Display quiz results
    public static void displayResult(
            int score, int totalQuestions) {

        if (totalQuestions <= 0) {

            System.out.println("No quiz results available.");

        } else {

            // Calculate percentage
            double percentage =
                    (double) score / totalQuestions * 100;

            System.out.println();
            System.out.println("===== QUIZ RESULTS =====");

            System.out.println("Correct Answers: "
                    + score + "/" + totalQuestions);

            System.out.printf("Percentage: %.2f%%%n", percentage);

            // Display performance message
            if (percentage >= 80) {

                System.out.println("Excellent work!");

            } else if (percentage >= 50) {

                System.out.println("Good effort! Keep practising.");

            } else {

                System.out.println("Keep learning and try again!");
            }

            System.out.println("========================");
        }
    }
}
