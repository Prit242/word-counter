import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Create a Scanner object to capture real-time user keyboard input
        Scanner scanner = new Scanner(System.in);

        System.out.println("_______________________________________________");
        System.out.println("      Welcome to NLP Text Analyzer Tool        ");
        System.out.println("_______________________________________________");
        System.out.println(" Enter your text to analyze.");

        // Keep the application running inside a loop until the user wants to quit
        while (true) {
            System.out.print("Enter text: ");
            String userInput = scanner.nextLine();

            // Check if the user wants to stop the program (case-insensitive)
            if (userInput.equalsIgnoreCase("exit")) {
                System.out.println("\nThank you for using Text Analyzer. Goodbye!");
                break; // Break the infinite loop to exit
            }

            // Clean the text by removing leading and trailing spaces
            String cleanedText = userInput.trim();

            // Edge Case Validation: Check if input is empty or just white spaces
            if (cleanedText.isEmpty()) {
                System.out.println(">> Error: Please write something. Cannot analyze blank input.\n");
                continue; // Skip the rest of the loop and ask for input again
            }

            // NLP Tokenization: Split text by one or more spaces using regex "\\s+"
            String[] tokens = cleanedText.split("\\s+");
            int totalWords = tokens.length;

            // Metric Calculation: Count characters excluding blank spaces
            int totalCharsNoSpaces = cleanedText.replace(" ", "").length();

            // Advanced NLP Metric: Calculate average length of words in the sentence
            double sumOfWordLengths = 0;
            for (String word : tokens) {
                sumOfWordLengths += word.length();
            }
            double averageWordLength = sumOfWordLengths / totalWords;

            // Displaying the structured analytics dashboard
            System.out.println("\n----------------- ANALYSIS REPORT -----------------");
            System.out.println("• Raw Text Summary    : " + (userInput.length() > 30 ? userInput.substring(0, 30) + "..." : userInput));
            System.out.println("• Total Word Count    : " + totalWords);
            System.out.println("• Character Count     : " + totalCharsNoSpaces + " (excluding spaces)");
            // Format average to 2 decimal places
            System.out.printf("• Avg. Word Length    : %.2f letters per word\n", averageWordLength);
            System.out.println("---------------------------------------------------\n");
        }

        // Close the scanner resource to prevent memory leaks
        scanner.close();
    }
}