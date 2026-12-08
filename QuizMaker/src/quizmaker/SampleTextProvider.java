
package quizmaker;

public class SampleTextProvider {

    // Get sample learning material
    public static String getSampleText(String subject) {

        if (subject.equalsIgnoreCase("Computer Science")) {

            return "Computer science is the study of computers "
                    + "and computational systems. Programming "
                    + "languages are used to create software and "
                    + "applications. Algorithms are step-by-step "
                    + "instructions used to solve problems.";

        } else if (subject.equalsIgnoreCase("Biology")) {

            return "Photosynthesis is the process by which green "
                    + "plants produce their own food. Plants use "
                    + "sunlight, water and carbon dioxide to produce "
                    + "glucose and oxygen. Chlorophyll absorbs "
                    + "sunlight for photosynthesis.";

        } else if (subject.equalsIgnoreCase("History")) {

            return "The Industrial Revolution began in Britain "
                    + "during the eighteenth century. It introduced "
                    + "new machines and methods of production. "
                    + "Factories became more common and many people "
                    + "moved to cities for employment.";

        } else {

            return "Subject not found.";
        }
    }

    // Display available subjects
    public static void displaySubjects() {

        System.out.println("Available Subjects:");
        System.out.println("1. Computer Science");
        System.out.println("2. Biology");
        System.out.println("3. History");
    }
}
