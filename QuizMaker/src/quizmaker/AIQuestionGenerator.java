/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
import org.json.JSONArray;
import org.json.JSONObject;

public class AIQuestionGenerator extends QuestionGenerator{
    
    @Override
    public Question[] generateQuestions(
            String subject,
            String material,
            int numberOfQuestions,
            AIService aiService
    ) throws Exception {

        String prompt =
                "Create exactly " + numberOfQuestions
                + " multiple-choice questions.\n"
                + "Subject: " + subject + "\n"
                + "Learning material:\n" + material + "\n\n"
                + "Return ONLY valid JSON in this format:\n"
                + "{ \"questions\": ["
                + "{"
                + "\"question\": \"Question text\","
                + "\"options\": [\"A\", \"B\", \"C\", \"D\"],"
                + "\"correctAnswer\": 0,"
                + "\"explanation\": \"Explanation\""
                + "}"
                + "]}\n"
                + "Rules:\n"
                + "1. Exactly four options per question.\n"
                + "2. correctAnswer must be 0, 1, 2 or 3.\n"
                + "3. Use the selected subject and material.\n"
                + "4. Do not include markdown code fences.";

        String response = aiService.generateResponse(prompt);

        JSONObject root = new JSONObject(response);

        String content = root
                .getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content");

        JSONObject result = new JSONObject(content);

        JSONArray questionsJson =
                result.getJSONArray("questions");

        if (questionsJson.length() != numberOfQuestions) {
            throw new Exception(
                    "ILMU returned an unexpected number of questions."
            );
        }

        Question[] questions =
                new Question[numberOfQuestions];

        for (int i = 0; i < numberOfQuestions; i++) {

            JSONObject q = questionsJson.getJSONObject(i);

            JSONArray optionsJson = q.getJSONArray("options");

            if (optionsJson.length() != 4) {
                throw new Exception(
                        "Question must have exactly four options."
                );
            }

            String[] options = new String[4];

            for (int j = 0; j < 4; j++) {
                options[j] = optionsJson.getString(j);
            }

            questions[i] = new Question(
                    q.getString("question"),
                    options,
                    q.getInt("correctAnswer"),
                    q.getString("explanation"),
                    subject,
                    "Selected difficulty"
            );
        }

        return questions;
    }
}
