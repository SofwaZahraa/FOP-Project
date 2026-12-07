/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
public class EasyQuestionGenerator extends AIQuestionGenerator {
    
    @Override
    public Question[] generateQuestions(
            String subject,
            String material,
            int numberOfQuestions,
            AIService aiService
    ) throws Exception {

        String easyMaterial =
                "Difficulty: EASY. "
                + "Create simple questions that test basic "
                + "knowledge and understanding.\n"
                + material;

        return super.generateQuestions(
                subject,
                easyMaterial,
                numberOfQuestions,
                aiService
        );
    }
}
