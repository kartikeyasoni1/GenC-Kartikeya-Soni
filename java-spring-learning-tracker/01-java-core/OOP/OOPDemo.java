import java.util.ArrayList;
import java.util.List;

public class OOPDemo {
    public static void main(String[] args) {
        
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat = new Cat("Whiskers", 2, true);
        
        System.out.println("=== Animal Demo ===");
        demonstratePolymorphism(dog);
        demonstratePolymorphism(cat);
        
        System.out.println("\n=== Shape Demo ===");
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        
        demonstrateShapes(circle);
        demonstrateShapes(rectangle);
        
        System.out.println("\n=== Inheritance Demo ===");
        dog.fetch();
        dog.wagTail();
        cat.purr();
        cat.climb();
    }
    
    public static void demonstratePolymorphism(Animal animal) {
        System.out.println("Animal: " + animal.getName());
        animal.makeSound();
        animal.eat();
        animal.sleep();
        System.out.println();
    }
    
    public static void demonstrateShapes(Shape shape) {
        shape.display();
        shape.printShapeInfo();
        System.out.println();
    }
} 