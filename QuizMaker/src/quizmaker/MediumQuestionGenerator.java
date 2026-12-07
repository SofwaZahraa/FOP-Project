/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
public class MediumQuestionGenerator extends AIQuestionGenerator {
    @Override
    public Question[] generateQuestions(
            String subject,
            String material,
            int numberOfQuestions,
            AIService aiService
    ) throws Exception {

        String mediumMaterial =
                "Difficulty: MEDIUM. "
                + "Create questions that test understanding "
                + "and application of concepts.\n"
                + material;

        return super.generateQuestions(
                subject,
                mediumMaterial,
                numberOfQuestions,
                aiService
        );
    }
}
