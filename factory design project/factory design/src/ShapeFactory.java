public class ShapeFactory {

    // Returns a Shape object based on the input type
    public Shape getShape(String shapeType) {
        if (shapeType == null) return null;

        return switch (shapeType.toLowerCase()) {
            case "circle" -> new Circle();
            case "square" -> new Square();
            case "rectangle" -> new Rectangle();
            default -> null;
        };
    };
};
