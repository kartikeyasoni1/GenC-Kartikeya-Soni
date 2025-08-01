import java.util.*;
import java.util.function.*;

interface MathOperation {
    int operate(int a, int b);
}

interface StringProcessor {
    String process(String input);
}

class Employee {
    private String name;
    private int age;
    private double salary;
    private String department;
    
    public Employee(String name, int age, double salary, String department) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.department = department;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    
    @Override
    public String toString() {
        return String.format("Employee{name='%s', age=%d, salary=%.2f, dept='%s'}", 
                           name, age, salary, department);
    }
}

public class LambdaExpressions {
    public static void main(String[] args) {
        demonstrateBasicLambdas();
        demonstrateFunctionalInterfaces();
        demonstrateMethodReferences();
        demonstrateBuiltInFunctionalInterfaces();
        demonstrateComplexLambdas();
    }
    
    public static void demonstrateBasicLambdas() {
        System.out.println("=== Basic Lambda Expressions ===");
        
        MathOperation addition = (a, b) -> a + b;
        MathOperation subtraction = (a, b) -> a - b;
        MathOperation multiplication = (a, b) -> {
            System.out.println("Multiplying " + a + " and " + b);
            return a * b;
        };
        
        System.out.println("10 + 5 = " + operate(10, 5, addition));
        System.out.println("10 - 5 = " + operate(10, 5, subtraction));
        System.out.println("10 * 5 = " + operate(10, 5, multiplication));
        
        StringProcessor upperCase = s -> s.toUpperCase();
        StringProcessor addPrefix = s -> "PREFIX_" + s;
        StringProcessor reverse = s -> new StringBuilder(s).reverse().toString();
        
        String text = "hello world";
        System.out.println("Original: " + text);
        System.out.println("Upper case: " + upperCase.process(text));
        System.out.println("With prefix: " + addPrefix.process(text));
        System.out.println("Reversed: " + reverse.process(text));
        System.out.println();
    }
    
    public static int operate(int a, int b, MathOperation operation) {
        return operation.operate(a, b);
    }
    
    public static void demonstrateFunctionalInterfaces() {
        System.out.println("=== Functional Interfaces ===");
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");
        
        names.forEach(name -> System.out.println("Hello " + name));
        
        names.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println("Sorted names: " + names);
        
        Runnable task = () -> System.out.println("Task executed by " + Thread.currentThread().getName());
        Thread thread = new Thread(task);
        thread.start();
        
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println();
    }
    
    public static void demonstrateMethodReferences() {
        System.out.println("=== Method References ===");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        
        System.out.println("Using method reference for forEach:");
        words.forEach(System.out::println);
        
        System.out.println("Using method reference for sorting:");
        words.sort(String::compareTo);
        System.out.println("Sorted: " + words);
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<String> stringNumbers = new ArrayList<>();
        
        numbers.forEach(n -> stringNumbers.add(String.valueOf(n)));
        System.out.println("Converted to strings: " + stringNumbers);
        
        List<String> upperWords = new ArrayList<>();
        words.forEach(word -> upperWords.add(word.toUpperCase()));
        System.out.println("Upper case words: " + upperWords);
        
        System.out.println();
    }
    
    public static void demonstrateBuiltInFunctionalInterfaces() {
        System.out.println("=== Built-in Functional Interfaces ===");
        
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        
        List<Integer> numbers = Arrays.asList(-2, -1, 0, 1, 2, 3, 4, 5);
        
        System.out.println("Even numbers:");
        numbers.stream().filter(isEven).forEach(System.out::println);
        
        System.out.println("Positive and even numbers:");
        numbers.stream().filter(isPositive.and(isEven)).forEach(System.out::println);
        
        Function<String, Integer> stringLength = String::length;
        Function<Integer, String> intToString = Object::toString;
        
        List<String> texts = Arrays.asList("hello", "world", "java", "lambda");
        System.out.println("String lengths:");
        texts.stream().map(stringLength).forEach(System.out::println);
        
        Consumer<String> printer = System.out::println;
        System.out.println("Using consumer:");
        texts.forEach(printer);
        
        Supplier<Double> randomSupplier = Math::random;
        System.out.println("Random numbers:");
        for (int i = 0; i < 3; i++) {
            System.out.println(randomSupplier.get());
        }
        
        System.out.println();
    }
    
    public static void demonstrateComplexLambdas() {
        System.out.println("=== Complex Lambda Examples ===");
        
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30, 75000, "Engineering"),
            new Employee("Bob", 25, 65000, "Marketing"),
            new Employee("Charlie", 35, 85000, "Engineering"),
            new Employee("Diana", 28, 70000, "Sales"),
            new Employee("Eve", 32, 80000, "Engineering")
        );
        
        System.out.println("All employees:");
        employees.forEach(System.out::println);
        
        System.out.println("\nEngineering employees sorted by salary:");
        employees.stream()
            .filter(emp -> "Engineering".equals(emp.getDepartment()))
            .sorted((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()))
            .forEach(System.out::println);
        
        System.out.println("\nEmployee names with salary > 70000:");
        employees.stream()
            .filter(emp -> emp.getSalary() > 70000)
            .map(Employee::getName)
            .forEach(System.out::println);
        
        Optional<Employee> highestPaid = employees.stream()
            .max(Comparator.comparingDouble(Employee::getSalary));
        
        highestPaid.ifPresent(emp -> 
            System.out.println("\nHighest paid employee: " + emp));
        
        Map<String, List<Employee>> employeesByDept = new HashMap<>();
        employees.forEach(emp -> {
            employeesByDept.computeIfAbsent(emp.getDepartment(), k -> new ArrayList<>())
                          .add(emp);
        });
        
        System.out.println("\nEmployees grouped by department:");
        employeesByDept.forEach((dept, empList) -> {
            System.out.println(dept + ": " + empList.size() + " employees");
        });
    }
} 