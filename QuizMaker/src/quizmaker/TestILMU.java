/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
public class TestILMU {
    public static void main(String[] args) {

        AIService ai = new AIService();

        try {
            String result = ai.generateResponse(
                    "Create one easy biology multiple-choice "
                    + "question about photosynthesis."
            );

            System.out.println("ILMU CONNECTION SUCCESSFUL!");
            System.out.println(result);

        } catch (Exception e) {
            System.out.println("Connection failed:");
            System.out.println(e.getMessage());
        }
    }
}
