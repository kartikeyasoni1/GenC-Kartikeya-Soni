import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        demonstrateList();
        demonstrateSet();
        demonstrateMap();
    }
    
    public static void demonstrateList() {
        System.out.println("=== List Example ===");
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        System.out.println("Fruits: " + fruits);
        System.out.println("First fruit: " + fruits.get(0));
        System.out.println();
    }
    
    public static void demonstrateSet() {
        System.out.println("=== Set Example ===");
        Set<String> uniqueColors = new HashSet<>();
        uniqueColors.add("Red");
        uniqueColors.add("Blue");
        uniqueColors.add("Red"); // Duplicate will be ignored
        System.out.println("Unique colors: " + uniqueColors);
        System.out.println();
    }
    
    public static void demonstrateMap() {
        System.out.println("=== Map Example ===");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 35);
        System.out.println("Ages: " + ages);
        System.out.println("Alice's age: " + ages.get("Alice"));
    }
} 