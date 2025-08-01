import java.util.*;
import java.util.stream.*;

class Product {
    private String name;
    private String category;
    private double price;
    private int stock;
    
    public Product(String name, String category, double price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
    
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    
    @Override
    public String toString() {
        return String.format("Product{name='%s', category='%s', price=%.2f, stock=%d}", 
                           name, category, price, stock);
    }
}

public class StreamAPIExamples {
    public static void main(String[] args) {
        demonstrateBasicStreamOperations();
        demonstrateIntermediateOperations();
        demonstrateTerminalOperations();
        demonstrateCollectors();
        demonstrateSpecializedStreams();
        demonstrateParallelStreams();
    }
    
    public static void demonstrateBasicStreamOperations() {
        System.out.println("=== Basic Stream Operations ===");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        System.out.println("Original numbers: " + numbers);
        
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        
        List<Integer> doubledNumbers = numbers.stream()
            .map(n -> n * 2)
            .collect(Collectors.toList());
        System.out.println("Doubled numbers: " + doubledNumbers);
        
        int sum = numbers.stream()
            .filter(n -> n > 5)
            .mapToInt(Integer::intValue)
            .sum();
        System.out.println("Sum of numbers > 5: " + sum);
        
        System.out.println();
    }
    
    public static void demonstrateIntermediateOperations() {
        System.out.println("=== Intermediate Operations ===");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "apple", "date", "elderberry", "cherry");
        
        System.out.println("Original words: " + words);
        
        List<String> processed = words.stream()
            .distinct()
            .filter(word -> word.length() > 4)
            .map(String::toUpperCase)
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Processed (distinct, length > 4, uppercase, sorted): " + processed);
        
        List<String> limitedWords = words.stream()
            .skip(2)
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Skip 2, limit 3: " + limitedWords);
        
        List<Character> allChars = words.stream()
            .flatMap(word -> word.chars().mapToObj(c -> (char) c))
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("All unique characters: " + allChars);
        
        System.out.println();
    }
    
    public static void demonstrateTerminalOperations() {
        System.out.println("=== Terminal Operations ===");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        long count = numbers.stream().filter(n -> n % 2 == 0).count();
        System.out.println("Count of even numbers: " + count);
        
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        max.ifPresent(value -> System.out.println("Maximum: " + value));
        
        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        min.ifPresent(value -> System.out.println("Minimum: " + value));
        
        Optional<Integer> first = numbers.stream().filter(n -> n > 5).findFirst();
        first.ifPresent(value -> System.out.println("First number > 5: " + value));
        
        boolean anyEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        System.out.println("Any even numbers: " + anyEven);
        
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        System.out.println("All positive: " + allPositive);
        
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
        System.out.println("None negative: " + noneNegative);
        
        System.out.println("Numbers printed using forEach:");
        numbers.stream().filter(n -> n <= 3).forEach(System.out::print);
        System.out.println();
        
        Optional<Integer> reduced = numbers.stream().reduce((a, b) -> a + b);
        reduced.ifPresent(value -> System.out.println("Sum using reduce: " + value));
        
        System.out.println();
    }
    
    public static void demonstrateCollectors() {
        System.out.println("=== Collectors ===");
        
        List<Product> products = Arrays.asList(
            new Product("Laptop", "Electronics", 999.99, 50),
            new Product("Phone", "Electronics", 699.99, 100),
            new Product("Desk", "Furniture", 299.99, 25),
            new Product("Chair", "Furniture", 199.99, 30),
            new Product("Monitor", "Electronics", 399.99, 75),
            new Product("Bookshelf", "Furniture", 149.99, 15)
        );
        
        System.out.println("All products:");
        products.forEach(System.out::println);
        
        Map<String, List<Product>> productsByCategory = products.stream()
            .collect(Collectors.groupingBy(Product::getCategory));
        
        System.out.println("\nProducts grouped by category:");
        productsByCategory.forEach((category, productList) -> {
            System.out.println(category + ":");
            productList.forEach(p -> System.out.println("  " + p));
        });
        
        Map<String, Long> categoryCount = products.stream()
            .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
        
        System.out.println("\nProduct count by category:");
        categoryCount.forEach((category, count) -> 
            System.out.println(category + ": " + count + " products"));
        
        Map<String, Double> avgPriceByCategory = products.stream()
            .collect(Collectors.groupingBy(Product::getCategory, 
                    Collectors.averagingDouble(Product::getPrice)));
        
        System.out.println("\nAverage price by category:");
        avgPriceByCategory.forEach((category, avgPrice) -> 
            System.out.println(category + ": $" + String.format("%.2f", avgPrice)));
        
        String productNames = products.stream()
            .map(Product::getName)
            .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("\nAll product names: " + productNames);
        
        Map<Boolean, List<Product>> expensivePartition = products.stream()
            .collect(Collectors.partitioningBy(p -> p.getPrice() > 300));
        
        System.out.println("\nExpensive products (> $300):");
        expensivePartition.get(true).forEach(System.out::println);
        System.out.println("Affordable products (<= $300):");
        expensivePartition.get(false).forEach(System.out::println);
        
        System.out.println();
    }
    
    public static void demonstrateSpecializedStreams() {
        System.out.println("=== Specialized Streams ===");
        
        IntStream intStream = IntStream.range(1, 11);
        System.out.println("IntStream sum (1-10): " + intStream.sum());
        
        DoubleStream doubleStream = DoubleStream.of(1.1, 2.2, 3.3, 4.4, 5.5);
        System.out.println("DoubleStream average: " + doubleStream.average().orElse(0.0));
        
        LongStream longStream = LongStream.rangeClosed(1, 5);
        System.out.println("LongStream product: " + 
            longStream.reduce(1, (a, b) -> a * b));
        
        IntStream.range(1, 21)
            .filter(n -> n % 3 == 0)
            .forEach(n -> System.out.print(n + " "));
        System.out.println("(numbers 1-20 divisible by 3)");
        
        String text = "Hello World";
        text.chars()
            .mapToObj(c -> (char) c)
            .filter(Character::isUpperCase)
            .forEach(System.out::print);
        System.out.println(" (uppercase characters)");
        
        OptionalInt maxOdd = IntStream.range(1, 20)
            .filter(n -> n % 2 == 1)
            .max();
        maxOdd.ifPresent(max -> System.out.println("Max odd number (1-19): " + max));
        
        System.out.println();
    }
    
    public static void demonstrateParallelStreams() {
        System.out.println("=== Parallel Streams ===");
        
        List<Integer> largeList = IntStream.range(1, 1000000)
            .boxed()
            .collect(Collectors.toList());
        
        long startTime = System.currentTimeMillis();
        long sequentialSum = largeList.stream()
            .mapToLong(Integer::longValue)
            .sum();
        long sequentialTime = System.currentTimeMillis() - startTime;
        
        startTime = System.currentTimeMillis();
        long parallelSum = largeList.parallelStream()
            .mapToLong(Integer::longValue)
            .sum();
        long parallelTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Sequential sum: " + sequentialSum + " (took " + sequentialTime + "ms)");
        System.out.println("Parallel sum: " + parallelSum + " (took " + parallelTime + "ms)");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        
        System.out.println("Sequential processing:");
        words.stream()
            .map(word -> {
                System.out.println("Processing: " + word + " on " + Thread.currentThread().getName());
                return word.toUpperCase();
            })
            .forEach(result -> System.out.println("Result: " + result));
        
        System.out.println("\nParallel processing:");
        words.parallelStream()
            .map(word -> {
                System.out.println("Processing: " + word + " on " + Thread.currentThread().getName());
                return word.toUpperCase();
            })
            .forEach(result -> System.out.println("Result: " + result));
    }
} 