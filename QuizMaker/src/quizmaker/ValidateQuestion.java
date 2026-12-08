
package quizmaker;

public class ValidateQuestion {

    // Check one question
    public static boolean isValid(Question question) {

        if (question == null) {
            return false;
        }

        // Check question text
        if (question.getQuestionText() == null ||
                question.getQuestionText().trim().isEmpty()) {

            return false;
        }

        // Get the answer options
        String[] options = question.getOptions();

        // Check number of options
        if (options.length != 4) {
            return false;
        }

        // Check each option
        for (int i = 0; i < options.length; i++) {

            if (options[i] == null ||
                    options[i].trim().isEmpty()) {

                return false;
            }
        }

        // Check correct answer
        int answer = question.getCorrectAnswer();

        if (answer < 0 || answer > 3) {
            return false;
        }

        // Check explanation
        if (question.getExplanation() == null ||
                question.getExplanation().trim().isEmpty()) {

            return false;
        }

        return true;
    }

    // Check all questions
    public static boolean areAllValid(Question[] questions) {

        if (questions == null || questions.length == 0) {
            return false;
        }

        for (int i = 0; i < questions.length; i++) {

            if (!isValid(questions[i])) {
                return false;
            }
        }

        return true;
    }
}
