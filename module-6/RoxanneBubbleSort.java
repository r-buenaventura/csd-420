/*
Name: Roxanne Buenaventura
Course: CSD420
Date: 22 November 2026
Description: This program demonstrates bubble sort using two generic methods. The first method uses Comparable to sort elements in their natural order, while the second uses Comparator to allow custom sorting. Several test cases are included to verify that both methods correctly sort different types of data.
*/


import java.util.Arrays;
import java.util.Comparator;

public class RoxanneBubbleSort {

    /**
     * Sorts an array using bubble sort and Comparable.
     * Elements are arranged in their natural order.
     *
     * @param array the array to sort
     * @param <E> the type of elements in the array
     */
    public static <E extends Comparable<E>> void bubbleSort(E[] array) {
        boolean swapped;

        for (int i = 0; i < array.length - 1; i++) {
            swapped = false;

            for (int j = 0; j < array.length - 1 - i; j++) {
                // Compare neighboring elements
                if (array[j].compareTo(array[j + 1]) > 0) {
                    E temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            // Stop early if the array is already sorted
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * Sorts an array using bubble sort and Comparator.
     * The Comparator determines the sorting order.
     *
     * @param array the array to sort
     * @param comparator defines how elements are compared
     * @param <E> the type of elements in the array
     */
    public static <E> void bubbleSort(
            E[] array, Comparator<? super E> comparator) {

        boolean swapped;

        for (int i = 0; i < array.length - 1; i++) {
            swapped = false;

            for (int j = 0; j < array.length - 1 - i; j++) {
                // Use the Comparator to compare elements
                if (comparator.compare(array[j], array[j + 1]) > 0) {
                    E temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            // Stop early when no swaps are needed
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * Checks whether the actual array matches the expected
     * result and displays PASS or FAIL.
     */
    public static <E> void testSort(
            String testName, E[] actual, E[] expected) {

        System.out.println(testName);
        System.out.println("Expected: " + Arrays.toString(expected));
        System.out.println("Actual:   " + Arrays.toString(actual));

        if (Arrays.equals(actual, expected)) {
            System.out.println("Test PASSED\n");
        } else {
            System.out.println("Test FAILED\n");
        }
    }

    public static void main(String[] args) {

        // Test 1: Comparable with integers
        Integer[] numbers = {8, 3, 5, 1, 9, 2};
        bubbleSort(numbers);
        testSort("Test 1: Integer Ascending",
                numbers, new Integer[]{1, 2, 3, 5, 8, 9});

        // Test 2: Comparable with strings
        String[] words = {"Mocha", "Americano", "Latte", "Chai"};
        bubbleSort(words);
        testSort("Test 2: String Alphabetical",
                words, new String[]{"Americano", "Chai", "Latte", "Mocha"});

        // Test 3: Comparator with descending integers
        Integer[] scores = {75, 90, 60, 100, 85};
        bubbleSort(scores, Comparator.reverseOrder());
        testSort("Test 3: Integer Descending",
                scores, new Integer[]{100, 90, 85, 75, 60});

        // Test 4: Comparator with strings by length
        String[] drinks = {"Latte", "Tea", "Cappuccino", "Mocha"};
        bubbleSort(drinks, Comparator.comparingInt(String::length));
        testSort("Test 4: String Length",
                drinks, new String[]{"Tea", "Latte", "Mocha", "Cappuccino"});

        // Test 5: Comparable with duplicate values
        Integer[] duplicates = {4, 2, 4, 1, 2};
        bubbleSort(duplicates);
        testSort("Test 5: Duplicate Values",
                duplicates, new Integer[]{1, 2, 2, 4, 4});

        // Test 6: Already sorted array
        Integer[] sorted = {1, 2, 3, 4, 5};
        bubbleSort(sorted);
        testSort("Test 6: Already Sorted",
                sorted, new Integer[]{1, 2, 3, 4, 5});
    }
}
