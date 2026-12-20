
/*
 * Roxanne Buenaventura
 * CSD 420 - Module 11.2
 * Google Gson Programming Example
 *
 * Program Description:
 * This program demonstrates how Google Gson converts
 * Java arrays into JSON and converts JSON back into
 * Java arrays through serialization and deserialization.
 *
 * Adapted from:
 * Google. (n.d.). Gson user guide.
 * https://google.github.io/gson/UserGuide.html#array-examples
 */

import com.google.gson.Gson;
import java.util.Arrays;

public class GsonExample {

    public static void main(String[] args) {

        // Create a Gson object
        Gson gson = new Gson();

        // Create Java arrays
        int[] ints = {1, 2, 3, 4, 5};
        String[] strings = {"abc", "def", "ghi"};

        // Serialize Java arrays into JSON
        String intJson = gson.toJson(ints);
        String stringJson = gson.toJson(strings);

        System.out.println("Serialization:");
        System.out.println(intJson);
        System.out.println(stringJson);

        // Deserialize JSON back into Java arrays
        int[] ints2 = gson.fromJson(intJson, int[].class);
        String[] strings2 = gson.fromJson(
                stringJson, String[].class);

        System.out.println("\nDeserialization:");
        System.out.println(Arrays.toString(ints2));
        System.out.println(Arrays.toString(strings2));
    }
}
