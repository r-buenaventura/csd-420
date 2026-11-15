/*
 * Program: RoxanneWordCollection
 * Course: CSD-420
 *
 * Description:
 * This program reads a collection of coffee-related words from
 * a text file named collection_of_words.txt. It uses a TreeSet
 * to remove duplicate words and automatically sort them in
 * alphabetical order.
 *
 * The program displays the unique words in both ascending
 * and descending order. It also includes test code to verify
 * that duplicates were removed and the words are sorted
 * correctly.
 *
 * All words are converted to lowercase so that words with
 * different capitalization are treated as duplicates.
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.TreeSet;

public class RoxanneWordCollection {

    /*
     * Reads words from the text file and stores them in a TreeSet.
     * TreeSet automatically removes duplicates and sorts the words.
     */
    public static TreeSet<String> readWords(String fileName)
            throws FileNotFoundException {

        // Create a TreeSet to store unique coffee-related words.
        TreeSet<String> words = new TreeSet<>();

        // Open the text file using Scanner.
        // Try-with-resources automatically closes the Scanner.
        try (Scanner input = new Scanner(new File(fileName))) {

            // Continue reading until there are no more words.
            while (input.hasNext()) {

                // Convert words to lowercase and remove punctuation.
                String word = input.next()
                        .toLowerCase()
                        .replaceAll("^[^a-z]+|[^a-z]+$", "");

                // Add the word if it is not empty.
                // Duplicate words are automatically ignored.
                if (!word.isEmpty()) {
                    words.add(word);
                }
            }
        }

        // Return the collection of unique, sorted words.
        return words;
    }

    /*
     * Tests the program using the provided coffee word file.
     * Verifies the number of unique words and sorting order.
     */
    public static void testWords(TreeSet<String> words) {

        System.out.println("\nRunning tests...");

        // Test 1: Verify that only 10 unique words remain.
        boolean noDuplicates = words.size() == 10;

        // Test 2: Verify the first and last words in ascending order.
        boolean ascendingCorrect =
                words.first().equals("americano")
                && words.last().equals("steamer");

        // Test 3: Verify the first and last words in descending order.
        boolean descendingCorrect =
                words.descendingSet().first().equals("steamer")
                && words.descendingSet().last().equals("americano");

        // Display the results of each test.
        System.out.println("Duplicate removal: "
                + (noDuplicates ? "PASSED" : "FAILED"));

        System.out.println("Ascending order: "
                + (ascendingCorrect ? "PASSED" : "FAILED"));

        System.out.println("Descending order: "
                + (descendingCorrect ? "PASSED" : "FAILED"));
    }

    public static void main(String[] args) {

        try {
            // Read the coffee-related words from the text file.
            TreeSet<String> words =
                    readWords("collection_of_words.txt");

            // Display the unique words in alphabetical order.
            System.out.println("Coffee words in ascending order:");

            for (String word : words) {
                System.out.println(word);
            }

            // Display the unique words in reverse alphabetical order.
            System.out.println("\nCoffee words in descending order:");

            for (String word : words.descendingSet()) {
                System.out.println(word);
            }

            // Run tests to verify the program works correctly.
            testWords(words);

        } catch (FileNotFoundException e) {

            // Display an error if the text file cannot be found.
            System.out.println("Error: File not found.");
        }
    }
}
