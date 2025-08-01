import java.util.*;

abstract class Vehicle {
    protected String model;
    protected String engine;
    protected int seats;
    
    public Vehicle(String model, String engine, int seats) {
        this.model = model;
        this.engine = engine;
        this.seats = seats;
    }
    
    public abstract void start();
    public abstract void stop();
    
    public void displayInfo() {
        System.out.println(getClass().getSimpleName() + 
                          " - Model: " + model + 
                          ", Engine: " + engine + 
                          ", Seats: " + seats);
    }
    
    public String getModel() { return model; }
    public String getEngine() { return engine; }
    public int getSeats() { return seats; }
}

class Car extends Vehicle {
    public Car(String model, String engine) {
        super(model, engine, 5);
    }
    
    @Override
    public void start() {
        System.out.println("Car " + model + " engine started with key");
    }
    
    @Override
    public void stop() {
        System.out.println("Car " + model + " engine stopped");
    }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String model, String engine) {
        super(model, engine, 2);
    }
    
    @Override
    public void start() {
        System.out.println("Motorcycle " + model + " engine kicked to start");
    }
    
    @Override
    public void stop() {
        System.out.println("Motorcycle " + model + " engine stopped");
    }
}

class Truck extends Vehicle {
    public Truck(String model, String engine) {
        super(model, engine, 3);
    }
    
    @Override
    public void start() {
        System.out.println("Truck " + model + " diesel engine started");
    }
    
    @Override
    public void stop() {
        System.out.println("Truck " + model + " engine stopped");
    }
}

class VehicleFactory {
    public static Vehicle createVehicle(String type, String model, String engine) {
        switch (type.toLowerCase()) {
            case "car":
                return new Car(model, engine);
            case "motorcycle":
                return new Motorcycle(model, engine);
            case "truck":
                return new Truck(model, engine);
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}

abstract class VehicleFactoryMethod {
    public abstract Vehicle createVehicle(String model, String engine);
    
    public Vehicle orderVehicle(String model, String engine) {
        Vehicle vehicle = createVehicle(model, engine);
        
        System.out.println("Processing order...");
        vehicle.displayInfo();
        
        System.out.println("Quality check passed");
        vehicle.start();
        vehicle.stop();
        
        System.out.println("Vehicle ready for delivery\n");
        return vehicle;
    }
}

class CarFactory extends VehicleFactoryMethod {
    @Override
    public Vehicle createVehicle(String model, String engine) {
        return new Car(model, engine);
    }
}

class MotorcycleFactory extends VehicleFactoryMethod {
    @Override
    public Vehicle createVehicle(String model, String engine) {
        return new Motorcycle(model, engine);
    }
}

class TruckFactory extends VehicleFactoryMethod {
    @Override
    public Vehicle createVehicle(String model, String engine) {
        return new Truck(model, engine);
    }
}

interface ComponentFactory {
    Engine createEngine();
    Wheel createWheel();
    Seat createSeat();
}

abstract class Engine {
    protected String type;
    protected int horsepower;
    
    public Engine(String type, int horsepower) {
        this.type = type;
        this.horsepower = horsepower;
    }
    
    public abstract void start();
    public String getType() { return type; }
    public int getHorsepower() { return horsepower; }
}

abstract class Wheel {
    protected int size;
    protected String material;
    
    public Wheel(int size, String material) {
        this.size = size;
        this.material = material;
    }
    
    public int getSize() { return size; }
    public String getMaterial() { return material; }
}

abstract class Seat {
    protected String material;
    protected String color;
    
    public Seat(String material, String color) {
        this.material = material;
        this.color = color;
    }
    
    public String getMaterial() { return material; }
    public String getColor() { return color; }
}

class GasolineEngine extends Engine {
    public GasolineEngine(int horsepower) {
        super("Gasoline", horsepower);
    }
    
    @Override
    public void start() {
        System.out.println("Gasoline engine (" + horsepower + "HP) started with ignition");
    }
}

class DieselEngine extends Engine {
    public DieselEngine(int horsepower) {
        super("Diesel", horsepower);
    }
    
    @Override
    public void start() {
        System.out.println("Diesel engine (" + horsepower + "HP) started with compression");
    }
}

class AlloyWheel extends Wheel {
    public AlloyWheel(int size) {
        super(size, "Alloy");
    }
}

class SteelWheel extends Wheel {
    public SteelWheel(int size) {
        super(size, "Steel");
    }
}

class LeatherSeat extends Seat {
    public LeatherSeat(String color) {
        super("Leather", color);
    }
}

class FabricSeat extends Seat {
    public FabricSeat(String color) {
        super("Fabric", color);
    }
}

class LuxuryVehicleFactory implements ComponentFactory {
    @Override
    public Engine createEngine() {
        return new GasolineEngine(300);
    }
    
    @Override
    public Wheel createWheel() {
        return new AlloyWheel(18);
    }
    
    @Override
    public Seat createSeat() {
        return new LeatherSeat("Brown");
    }
}

class EconomyVehicleFactory implements ComponentFactory {
    @Override
    public Engine createEngine() {
        return new GasolineEngine(150);
    }
    
    @Override
    public Wheel createWheel() {
        return new SteelWheel(16);
    }
    
    @Override
    public Seat createSeat() {
        return new FabricSeat("Gray");
    }
}

class CommercialVehicleFactory implements ComponentFactory {
    @Override
    public Engine createEngine() {
        return new DieselEngine(400);
    }
    
    @Override
    public Wheel createWheel() {
        return new SteelWheel(20);
    }
    
    @Override
    public Seat createSeat() {
        return new FabricSeat("Black");
    }
}

class VehicleBuilder {
    private ComponentFactory factory;
    
    public VehicleBuilder(ComponentFactory factory) {
        this.factory = factory;
    }
    
    public void buildVehicle(String type) {
        System.out.println("Building " + type + " vehicle:");
        
        Engine engine = factory.createEngine();
        Wheel wheel = factory.createWheel();
        Seat seat = factory.createSeat();
        
        engine.start();
        System.out.println("Installed " + wheel.getSize() + "\" " + wheel.getMaterial() + " wheels");
        System.out.println("Installed " + seat.getColor() + " " + seat.getMaterial() + " seats");
        System.out.println(type + " vehicle assembly completed\n");
    }
}

public class FactoryPatternExample {
    public static void main(String[] args) {
        demonstrateSimpleFactory();
        demonstrateFactoryMethod();
        demonstrateAbstractFactory();
    }
    
    public static void demonstrateSimpleFactory() {
        System.out.println("=== Simple Factory Pattern ===");
        
        Vehicle car = VehicleFactory.createVehicle("car", "Sedan", "V6");
        Vehicle motorcycle = VehicleFactory.createVehicle("motorcycle", "Sport", "600cc");
        Vehicle truck = VehicleFactory.createVehicle("truck", "Pickup", "V8 Diesel");
        
        List<Vehicle> vehicles = Arrays.asList(car, motorcycle, truck);
        
        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
            vehicle.start();
            vehicle.stop();
            System.out.println();
        }
        
        System.out.println("Simple Factory centralizes object creation");
        System.out.println("Client doesn't need to know concrete classes\n");
    }
    
    public static void demonstrateFactoryMethod() {
        System.out.println("=== Factory Method Pattern ===");
        
        VehicleFactoryMethod carFactory = new CarFactory();
        VehicleFactoryMethod motorcycleFactory = new MotorcycleFactory();
        VehicleFactoryMethod truckFactory = new TruckFactory();
        
        List<VehicleFactoryMethod> factories = Arrays.asList(carFactory, motorcycleFactory, truckFactory);
        String[] models = {"Luxury Sedan", "Racing Bike", "Heavy Duty"};
        String[] engines = {"V8", "1000cc", "Turbo Diesel"};
        
        for (int i = 0; i < factories.size(); i++) {
            factories.get(i).orderVehicle(models[i], engines[i]);
        }
        
        System.out.println("Factory Method allows subclasses to decide which class to instantiate");
        System.out.println("Each factory handles its own creation logic\n");
    }
    
    public static void demonstrateAbstractFactory() {
        System.out.println("=== Abstract Factory Pattern ===");
        
        ComponentFactory luxuryFactory = new LuxuryVehicleFactory();
        ComponentFactory economyFactory = new EconomyVehicleFactory();
        ComponentFactory commercialFactory = new CommercialVehicleFactory();
        
        VehicleBuilder luxuryBuilder = new VehicleBuilder(luxuryFactory);
        VehicleBuilder economyBuilder = new VehicleBuilder(economyFactory);
        VehicleBuilder commercialBuilder = new VehicleBuilder(commercialFactory);
        
        luxuryBuilder.buildVehicle("Luxury");
        economyBuilder.buildVehicle("Economy");
        commercialBuilder.buildVehicle("Commercial");
        
        System.out.println("Abstract Factory provides interface for creating families of related objects");
        System.out.println("Ensures compatibility between components of the same family");
        
        System.out.println("\nComponent Details:");
        demonstrateComponentCreation(luxuryFactory, "Luxury");
        demonstrateComponentCreation(economyFactory, "Economy");
        demonstrateComponentCreation(commercialFactory, "Commercial");
    }
    
    private static void demonstrateComponentCreation(ComponentFactory factory, String type) {
        System.out.println(type + " components:");
        Engine engine = factory.createEngine();
        Wheel wheel = factory.createWheel();
        Seat seat = factory.createSeat();
        
        System.out.println("  Engine: " + engine.getType() + " " + engine.getHorsepower() + "HP");
        System.out.println("  Wheel: " + wheel.getSize() + "\" " + wheel.getMaterial());
        System.out.println("  Seat: " + seat.getColor() + " " + seat.getMaterial());
        System.out.println();
    }
} 