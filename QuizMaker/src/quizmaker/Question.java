/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
public class Question {
    
    private String questionText;
    private String[] options;
    private int correctAnswer;
    private String explanation;
    private String subject;
    private String difficulty;

    public Question(String questionText,
                    String[] options,
                    int correctAnswer,
                    String explanation,
                    String subject,
                    String difficulty) {

        if (options == null || options.length != 4) {
            throw new IllegalArgumentException(
                    "A question must have exactly four options."
            );
        }

        if (correctAnswer < 0 || correctAnswer > 3) {
            throw new IllegalArgumentException(
                    "Correct answer must be between 0 and 3."
            );
        }

        this.questionText = questionText;
        this.options = options.clone();
        this.correctAnswer = correctAnswer;
        this.explanation = explanation;
        this.subject = subject;
        this.difficulty = difficulty;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getSubject() {
        return subject;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
