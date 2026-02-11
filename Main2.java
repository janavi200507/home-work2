import java.util.TreeMap;

public class Main2 {
    public static void main(String[] args) {

        // Create a TreeMap object called capitalCities
        TreeMap<String, String> capitalCities = new TreeMap<>();

        // Add keys and values (Country, City)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate key
        capitalCities.put("USA", "Washington DC");

        // Print the TreeMap
        System.out.println(capitalCities);
    }
}