public interface Shape {

    double calculateArea();

    double calculatePerimeter();

    void display();

    default void printShapeInfo() {
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    }
}
