import java.io.*;
import java.util.Scanner;

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        demonstrateBasicExceptionHandling();
        demonstrateCustomExceptions();
        demonstrateTryWithResources();
        demonstrateExceptionPropagation();
        demonstrateMultipleCatchBlocks();
    }
    
    public static void demonstrateBasicExceptionHandling() {
        System.out.println("=== Basic Exception Handling ===");
        
        try {
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing index 5: " + numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes");
        }
        
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e.getMessage());
        }
        System.out.println();
    }
    
    public static void demonstrateCustomExceptions() {
        System.out.println("=== Custom Exceptions ===");
        
        BankAccount account = new BankAccount("12345", 1000.0);
        
        try {
            account.deposit(500.0);
            account.withdraw(200.0);
            account.withdraw(1500.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Transaction failed: " + e.getMessage());
            System.out.println("Shortfall: $" + e.getAmount());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid operation: " + e.getMessage());
        }
        
        try {
            Person person = new Person("John", -5);
        } catch (InvalidAgeException e) {
            System.out.println("Person creation failed: " + e.getMessage());
        }
        System.out.println();
    }
    
    public static void demonstrateTryWithResources() {
        System.out.println("=== Try-with-Resources ===");
        
        String content = "Hello, World!\nThis is a test file.";
        
        try (StringWriter writer = new StringWriter();
             PrintWriter printWriter = new PrintWriter(writer)) {
            
            printWriter.println(content);
            printWriter.flush();
            System.out.println("Content written: " + writer.toString());
            
        } catch (Exception e) {
            System.out.println("Error writing content: " + e.getMessage());
        }
        
        try (Scanner scanner = new Scanner("10 20 30 invalid 40")) {
            while (scanner.hasNext()) {
                try {
                    int number = scanner.nextInt();
                    System.out.println("Read number: " + number);
                } catch (Exception e) {
                    System.out.println("Invalid input: " + scanner.next());
                }
            }
        }
        System.out.println();
    }
    
    public static void demonstrateExceptionPropagation() {
        System.out.println("=== Exception Propagation ===");
        
        try {
            methodA();
        } catch (IOException e) {
            System.out.println("Caught IOException in main: " + e.getMessage());
        }
        System.out.println();
    }
    
    public static void methodA() throws IOException {
        methodB();
    }
    
    public static void methodB() throws IOException {
        methodC();
    }
    
    public static void methodC() throws IOException {
        throw new IOException("Exception from methodC");
    }
    
    public static void demonstrateMultipleCatchBlocks() {
        System.out.println("=== Multiple Catch Blocks ===");
        
        String[] data = {"10", "20", "abc", "30"};
        
        for (String item : data) {
            try {
                int number = Integer.parseInt(item);
                int result = 100 / number;
                System.out.println("100 / " + number + " = " + result);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format: " + item);
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic error with: " + item);
            } catch (Exception e) {
                System.out.println("General error: " + e.getMessage());
            }
        }
        
        try {
            riskyOperation();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Illegal operation: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Runtime error: " + e.getMessage());
        }
    }
    
    public static void riskyOperation() {
        if (Math.random() > 0.5) {
            throw new IllegalArgumentException("Random illegal argument");
        } else {
            throw new IllegalStateException("Random illegal state");
        }
    }
} 