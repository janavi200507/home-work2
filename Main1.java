import java.util.LinkedHashMap;

public class Main1 {
    public static void main(String[] args) {

        // Create a LinkedHashMap object
        LinkedHashMap<String, String> capitalCities = new LinkedHashMap<>();

        // Add keys and values (Country, Capital)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Austria", "Vienna");
        capitalCities.put("Norway", "Oslo");

        // Duplicate key (will overwrite previous value)
        capitalCities.put("Norway", "Oslo");

        capitalCities.put("USA", "Washington DC");

        // Print the LinkedHashMap
        System.out.println(capitalCities);
    }
}