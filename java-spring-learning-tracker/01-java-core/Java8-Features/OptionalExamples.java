import java.util.*;
import java.util.function.Supplier;

class User {
    private String name;
    private String email;
    private Integer age;
    private Address address;
    
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    public User(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
    
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Optional<Integer> getAge() { return Optional.ofNullable(age); }
    public Optional<Address> getAddress() { return Optional.ofNullable(address); }
    
    public void setAge(Integer age) { this.age = age; }
    public void setAddress(Address address) { this.address = address; }
    
    @Override
    public String toString() {
        return String.format("User{name='%s', email='%s', age=%s}", name, email, age);
    }
}

class Address {
    private String street;
    private String city;
    private String zipCode;
    
    public Address(String street, String city, String zipCode) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }
    
    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getZipCode() { return zipCode; }
    
    @Override
    public String toString() {
        return String.format("Address{street='%s', city='%s', zipCode='%s'}", street, city, zipCode);
    }
}

public class OptionalExamples {
    public static void main(String[] args) {
        demonstrateOptionalCreation();
        demonstrateOptionalMethods();
        demonstrateOptionalChaining();
        demonstrateOptionalWithCollections();
        demonstrateOptionalBestPractices();
    }
    
    public static void demonstrateOptionalCreation() {
        System.out.println("=== Optional Creation ===");
        
        Optional<String> emptyOptional = Optional.empty();
        System.out.println("Empty optional: " + emptyOptional);
        System.out.println("Is empty: " + emptyOptional.isEmpty());
        
        Optional<String> nonEmptyOptional = Optional.of("Hello World");
        System.out.println("Non-empty optional: " + nonEmptyOptional);
        System.out.println("Is present: " + nonEmptyOptional.isPresent());
        
        String nullableValue = null;
        Optional<String> nullableOptional = Optional.ofNullable(nullableValue);
        System.out.println("Nullable optional: " + nullableOptional);
        
        String nonNullValue = "Not null";
        Optional<String> nonNullOptional = Optional.ofNullable(nonNullValue);
        System.out.println("Non-null optional: " + nonNullOptional);
        
        System.out.println();
    }
    
    public static void demonstrateOptionalMethods() {
        System.out.println("=== Optional Methods ===");
        
        Optional<String> presentValue = Optional.of("Java 8");
        Optional<String> emptyValue = Optional.empty();
        
        System.out.println("=== get() method ===");
        if (presentValue.isPresent()) {
            System.out.println("Present value: " + presentValue.get());
        }
        
        System.out.println("=== orElse() method ===");
        String result1 = presentValue.orElse("Default");
        String result2 = emptyValue.orElse("Default");
        System.out.println("Present orElse: " + result1);
        System.out.println("Empty orElse: " + result2);
        
        System.out.println("=== orElseGet() method ===");
        Supplier<String> supplier = () -> {
            System.out.println("Supplier called");
            return "Generated Default";
        };
        String result3 = presentValue.orElseGet(supplier);
        String result4 = emptyValue.orElseGet(supplier);
        System.out.println("Present orElseGet: " + result3);
        System.out.println("Empty orElseGet: " + result4);
        
        System.out.println("=== orElseThrow() method ===");
        try {
            String result5 = presentValue.orElseThrow(() -> new RuntimeException("Value not present"));
            System.out.println("Present orElseThrow: " + result5);
            
            String result6 = emptyValue.orElseThrow(() -> new RuntimeException("Value not present"));
            System.out.println("Empty orElseThrow: " + result6);
        } catch (RuntimeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        
        System.out.println("=== ifPresent() method ===");
        presentValue.ifPresent(value -> System.out.println("Value is present: " + value));
        emptyValue.ifPresent(value -> System.out.println("This won't be printed"));
        
        System.out.println();
    }
    
    public static void demonstrateOptionalChaining() {
        System.out.println("=== Optional Chaining ===");
        
        User user1 = new User("John", "john@example.com", 25);
        User user2 = new User("Jane", "jane@example.com");
        
        Address address = new Address("123 Main St", "Anytown", "12345");
        user1.setAddress(address);
        
        System.out.println("=== map() method ===");
        Optional<String> userName1 = Optional.of(user1).map(User::getName);
        System.out.println("User1 name: " + userName1.orElse("Unknown"));
        
        Optional<Integer> userAge1 = Optional.of(user1).flatMap(User::getAge);
        Optional<Integer> userAge2 = Optional.of(user2).flatMap(User::getAge);
        System.out.println("User1 age: " + userAge1.orElse(0));
        System.out.println("User2 age: " + userAge2.orElse(0));
        
        System.out.println("=== flatMap() method ===");
        Optional<String> userCity1 = Optional.of(user1)
            .flatMap(User::getAddress)
            .map(Address::getCity);
        System.out.println("User1 city: " + userCity1.orElse("Unknown"));
        
        Optional<String> userCity2 = Optional.of(user2)
            .flatMap(User::getAddress)
            .map(Address::getCity);
        System.out.println("User2 city: " + userCity2.orElse("Unknown"));
        
        System.out.println("=== filter() method ===");
        Optional<User> adultUser1 = Optional.of(user1)
            .filter(user -> user.getAge().orElse(0) >= 18);
        Optional<User> adultUser2 = Optional.of(user2)
            .filter(user -> user.getAge().orElse(0) >= 18);
        
        System.out.println("User1 is adult: " + adultUser1.isPresent());
        System.out.println("User2 is adult: " + adultUser2.isPresent());
        
        System.out.println();
    }
    
    public static void demonstrateOptionalWithCollections() {
        System.out.println("=== Optional with Collections ===");
        
        List<User> users = Arrays.asList(
            new User("Alice", "alice@example.com", 30),
            new User("Bob", "bob@example.com", 25),
            new User("Charlie", "charlie@example.com", 35)
        );
        
        Optional<User> firstUser = users.stream().findFirst();
        firstUser.ifPresent(user -> System.out.println("First user: " + user));
        
        Optional<User> userWithSpecificAge = users.stream()
            .filter(user -> user.getAge().orElse(0) == 25)
            .findFirst();
        userWithSpecificAge.ifPresent(user -> System.out.println("User aged 25: " + user));
        
        Optional<User> userNotFound = users.stream()
            .filter(user -> "David".equals(user.getName()))
            .findFirst();
        System.out.println("David found: " + userNotFound.isPresent());
        
        Optional<Integer> maxAge = users.stream()
            .flatMap(user -> user.getAge().stream())
            .max(Integer::compareTo);
        maxAge.ifPresent(age -> System.out.println("Max age: " + age));
        
        System.out.println("Users with known ages:");
        users.stream()
            .filter(user -> user.getAge().isPresent())
            .forEach(user -> System.out.println("  " + user.getName() + " is " + user.getAge().get() + " years old"));
        
        System.out.println();
    }
    
    public static void demonstrateOptionalBestPractices() {
        System.out.println("=== Optional Best Practices ===");
        
        System.out.println("=== DO: Use Optional as return type ===");
        Optional<String> config = getConfigValue("database.url");
        String dbUrl = config.orElse("jdbc:h2:mem:testdb");
        System.out.println("Database URL: " + dbUrl);
        
        System.out.println("=== DO: Chain operations ===");
        String processedValue = Optional.of("  Hello World  ")
            .map(String::trim)
            .map(String::toUpperCase)
            .filter(s -> s.length() > 5)
            .orElse("DEFAULT");
        System.out.println("Processed value: " + processedValue);
        
        System.out.println("=== DO: Use ifPresent for side effects ===");
        Optional<String> notification = getNotification();
        notification.ifPresent(msg -> sendNotification(msg));
        
        System.out.println("=== DO: Use orElseThrow for required values ===");
        try {
            String requiredConfig = getConfigValue("required.setting")
                .orElseThrow(() -> new IllegalStateException("Required config missing"));
            System.out.println("Required config: " + requiredConfig);
        } catch (IllegalStateException e) {
            System.out.println("Config error: " + e.getMessage());
        }
        
        System.out.println("=== DON'T: Use get() without checking ===");
        Optional<String> maybeValue = Optional.empty();
        if (maybeValue.isPresent()) {
            System.out.println("Safe get: " + maybeValue.get());
        } else {
            System.out.println("Value not present, avoiding get()");
        }
        
        System.out.println("=== DON'T: Use Optional for fields ===");
        User user = new User("Test", "test@example.com");
        System.out.println("User age present: " + user.getAge().isPresent());
        
        System.out.println();
    }
    
    private static Optional<String> getConfigValue(String key) {
        Map<String, String> config = Map.of(
            "database.url", "jdbc:postgresql://localhost:5432/mydb",
            "app.name", "MyApplication"
        );
        return Optional.ofNullable(config.get(key));
    }
    
    private static Optional<String> getNotification() {
        return Math.random() > 0.5 ? 
            Optional.of("You have new messages") : 
            Optional.empty();
    }
    
    private static void sendNotification(String message) {
        System.out.println("Notification sent: " + message);
    }
} 