/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
public abstract class QuestionGenerator {
    public abstract Question[] generateQuestions(
            String subject,
            String material,
            int numberOfQuestions,
            AIService aiService
    ) throws Exception;
}
