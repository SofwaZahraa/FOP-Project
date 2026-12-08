/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizmaker;

/**
 *
 * @author Sofwa Zahraa
 */
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.json.JSONArray;
import org.json.JSONObject;

public class WebServer {
    private static final int PORT = Integer.parseInt(
        System.getenv().getOrDefault("PORT", "8080")
    );

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(PORT), 0
        );

        // API endpoint
        server.createContext("/api/generate", new GenerateHandler());

        // Website files
        server.createContext("/", new WebsiteHandler());

        server.start();

        System.out.println("Website started!");
        System.out.println("Open: http://localhost:" + PORT);
    }

    // Handles quiz generation requests
    static class GenerateHandler implements HttpHandler {

        private final AIService aiService = new AIService();

        @Override
        public void handle(HttpExchange exchange) throws IOException {

            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
                sendResponse(exchange, 405,
                        new JSONObject().put("error", "POST required"));
                return;
            }

            try {
                String requestText = new String(
                        exchange.getRequestBody().readAllBytes(),
                        StandardCharsets.UTF_8
                );

                JSONObject request = new JSONObject(requestText);

                String subject = request.getString("subject");
                String difficulty = request.getString("difficulty");
                String material = request.getString("material");

                int numberOfQuestions =
                        request.getInt("numberOfQuestions");

                if (material.isBlank()
                        || numberOfQuestions < 1
                        || numberOfQuestions > 20) {

                    throw new IllegalArgumentException(
                            "Please provide valid quiz settings."
                    );
                }

                QuestionGenerator generator;

                switch (difficulty) {
                    case "Easy":
                        generator = new EasyQuestionGenerator();
                        break;

                    case "Medium":
                        generator = new MediumQuestionGenerator();
                        break;

                    case "Hard":
                        generator = new HardQuestionGenerator();
                        break;

                    default:
                        throw new IllegalArgumentException(
                                "Invalid difficulty."
                        );
                }

                Question[] questions = generator.generateQuestions(
                        subject,
                        material,
                        numberOfQuestions,
                        aiService
                );

                // Convert questions into JSON
                JSONArray questionArray = new JSONArray();

                for (Question question : questions) {

                    JSONObject item = new JSONObject();

                    item.put("question", question.getQuestionText());

                    JSONArray options = new JSONArray();

                    for (String option : question.getOptions()) {
                        options.put(option);
                    }

                    item.put("options", options);
                    item.put("correctAnswer",
                            question.getCorrectAnswer());
                    item.put("explanation",
                            question.getExplanation());

                    questionArray.put(item);
                }

                JSONObject response = new JSONObject();
                response.put("questions", questionArray);

                sendResponse(exchange, 200, response);

            } catch (Exception ex) {

                JSONObject error = new JSONObject();
                error.put("error", ex.getMessage() == null
                        ? "Quiz generation failed."
                        : ex.getMessage());

                sendResponse(exchange, 500, error);
            }
        }
    }

    // Serves HTML, CSS and JavaScript files
    static class WebsiteHandler implements HttpHandler {

        private final Path webRoot =
                Path.of("web").toAbsolutePath().normalize();

        @Override
        public void handle(HttpExchange exchange) throws IOException {

            String requestedPath =
                    exchange.getRequestURI().getPath();

            if (requestedPath.equals("/")) {
                requestedPath = "/index.html";
            }

            Path file = webRoot.resolve(
                    requestedPath.substring(1)
            ).normalize();

            if (!file.startsWith(webRoot)
                    || !Files.isRegularFile(file)) {

                exchange.sendResponseHeaders(404, -1);
                exchange.close();
                return;
            }

            String contentType = "application/octet-stream";

            String fileName = file.getFileName().toString();

            if (fileName.endsWith(".html")) {
                contentType = "text/html; charset=UTF-8";
            } else if (fileName.endsWith(".css")) {
                contentType = "text/css; charset=UTF-8";
            } else if (fileName.endsWith(".js")) {
                contentType = "application/javascript; charset=UTF-8";
            }

            byte[] content = Files.readAllBytes(file);

            exchange.getResponseHeaders().set(
                    "Content-Type", contentType
            );

            exchange.sendResponseHeaders(200, content.length);

            exchange.getResponseBody().write(content);
            exchange.close();
        }
    }

    // Sends JSON responses to the browser
    private static void sendResponse(
            HttpExchange exchange,
            int status,
            JSONObject response
    ) throws IOException {

        byte[] data = response.toString().getBytes(
                StandardCharsets.UTF_8
        );

        exchange.getResponseHeaders().set(
                "Content-Type", "application/json; charset=UTF-8"
        );

        exchange.sendResponseHeaders(status, data.length);

        exchange.getResponseBody().write(data);
        exchange.close();
    }
}
