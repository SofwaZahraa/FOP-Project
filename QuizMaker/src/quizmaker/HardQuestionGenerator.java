/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
public class HardQuestionGenerator extends AIQuestionGenerator {
    @Override
    public Question[] generateQuestions(
            String subject,
            String material,
            int numberOfQuestions,
            AIService aiService
    ) throws Exception {

        String hardMaterial =
                "Difficulty: HARD. "
                + "Create challenging questions that test "
                + "analysis, reasoning and deeper understanding.\n"
                + material;

        return super.generateQuestions(
                subject,
                hardMaterial,
                numberOfQuestions,
                aiService
        );
    }
}
