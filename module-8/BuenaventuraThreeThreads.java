/*
Name: Roxanne Buenaventura
Course: CSD 420
Date: 29 November 2026
Program Description: This program demonstrates multithreading in JavaFX by using three concurrent threads to generate random letters, digits, and special characters. Each thread generates 10,000 characters and displays them in a shared text area. Test code verifies that all characters are successfully generated and displayed.
*/

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import java.util.concurrent.ThreadLocalRandom;

public class BuenaventuraThreeThreads extends Application {

    // Define the number of characters for each thread
    private static final int CHARACTER_COUNT = 10000;

    // Define the three sets of characters
    private static final String LETTERS =
        "abcdefghijklmnopqrstuvwxyz";

    private static final String DIGITS =
        "0123456789";

    private static final String SYMBOLS =
        "!@#$%&*^";

    private TextArea textArea;

    @Override
    public void start(Stage primaryStage) {

        // Create the text area for displaying characters
        textArea = new TextArea();
        textArea.setWrapText(true);
        textArea.setEditable(false);

        // Create three threads with different character sets
        Thread letterThread = new Thread(
            () -> generateCharacters(LETTERS), "Letter Thread"
        );

        Thread digitThread = new Thread(
            () -> generateCharacters(DIGITS), "Digit Thread"
        );

        Thread symbolThread = new Thread(
            () -> generateCharacters(SYMBOLS), "Symbol Thread"
        );

        // Configure and display the application window
        Scene scene = new Scene(textArea, 700, 450);

        primaryStage.setTitle("Three Threads");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Start all three threads
        letterThread.start();
        digitThread.start();
        symbolThread.start();

        // Monitor completion without blocking the interface
        Thread testThread = new Thread(() -> {
            try {
                letterThread.join();
                digitThread.join();
                symbolThread.join();

                // Run tests after all characters are displayed
                Platform.runLater(() -> testOutput());

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Testing interrupted.");
            }
        });

        testThread.setDaemon(true);
        testThread.start();
    }

    // Generate and display individual random characters
    private void generateCharacters(String characters) {

        for (int i = 0; i < CHARACTER_COUNT; i++) {

            // Select a random character from the given set
            int index = ThreadLocalRandom.current()
                .nextInt(characters.length());

            char randomCharacter = characters.charAt(index);

            // Safely update the JavaFX text area
            Platform.runLater(() ->
                textArea.appendText(
                    String.valueOf(randomCharacter)
                )
            );

            // Briefly pause to encourage interleaving between threads
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    // Verify the number of characters displayed
    private void testOutput() {

        String output = textArea.getText();

        int letterCount = 0;
        int digitCount = 0;
        int symbolCount = 0;

        // Count each type of character
        for (char character : output.toCharArray()) {

            if (LETTERS.indexOf(character) >= 0) {
                letterCount++;

            } else if (DIGITS.indexOf(character) >= 0) {
                digitCount++;

            } else if (SYMBOLS.indexOf(character) >= 0) {
                symbolCount++;
            }
        }

        // Display test results in the terminal
        System.out.println("--- Three Threads Test Results ---");

        printTest("Letters", letterCount, CHARACTER_COUNT);
        printTest("Digits", digitCount, CHARACTER_COUNT);
        printTest("Symbols", symbolCount, CHARACTER_COUNT);

        printTest("Total characters", output.length(),
            CHARACTER_COUNT * 3);

        // Verify that the character types are interleaved
        int transitions = 0;

        for (int i = 1; i < output.length(); i++) {
            if (getCharacterType(output.charAt(i)) !=
                getCharacterType(output.charAt(i - 1))) {

                transitions++;
            }
        }

        System.out.println("Interleaving test: " +
            (transitions > 2 ? "PASSED" : "FAILED"));
    }

    // Identify the category of a character
    private int getCharacterType(char character) {

        if (LETTERS.indexOf(character) >= 0) {
            return 1;
        }

        if (DIGITS.indexOf(character) >= 0) {
            return 2;
        }

        return 3;
    }

    // Display the result of an individual test
    private void printTest(String name, int actual,
                           int expected) {

        System.out.println(name + ": " + actual +
            " - " + (actual == expected ? "PASSED" : "FAILED"));
    }

    public static void main(String[] args) {
        launch(args);
    }
}