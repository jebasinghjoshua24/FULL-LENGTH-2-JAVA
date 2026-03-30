import java.util.*; 
abstract class Vehicle { 
    private String model; 
    private double fuelLevel; 
    public Vehicle(String model, double fuelLevel) { 
        this.model = model; 
        this.fuelLevel = fuelLevel; 
    } 
    public String getModel() { return model; } 
    public double getFuelLevel() { return fuelLevel; } 
    public abstract void startEngine(); 
    @Override 
    public String toString() { 
        return String.format("Vehicle: %s | Fuel: %.1f%%", model, fuelLevel); 
    } 
} 
class Car extends Vehicle { 
    private int doors; 
    public Car(String model, double fuelLevel, int doors) { 
        super(model, fuelLevel); 
        this.doors = doors; 
    } 
    @Override 
    public void startEngine() { 
        System.out.println("Starting Car '" + getModel() + "'... Vroom!"); 
    } 
    @Override 
    public String toString() { 
        return super.toString() + " | Doors: " + doors; 
    } 
} 
class Truck extends Vehicle { 
    private double capacity; 
    public Truck(String model, double fuelLevel, double capacity) { 
        super(model, fuelLevel); 
        this.capacity = capacity; 
    } 
    @Override 
    public void startEngine() { 
        System.out.println("Starting Truck '" + getModel() + "'... RUMBLE!"); 
    } 
    @Override 
    public String toString() { 
        return super.toString() + " | Capacity: " + capacity + " Tons"; 
    } 
} 
class FleetManager { 
    private List<Vehicle> fleet; 
    public FleetManager() { 
        this.fleet = new ArrayList<>(); 
    } 
    public void addVehicle(Vehicle vehicle) { 
        fleet.add(vehicle); 
    } 
    public void manageFleet() { 
        System.out.println("\n--- RUNNING FLEET DIAGNOSTICS ---"); 
        if (fleet.isEmpty()) { 
            System.out.println("Fleet is empty."); 
        } else { 
            for (Vehicle v : fleet) { 
                System.out.println(v); 
                v.startEngine(); // Polymorphic method call 
            } 
        } 
        System.out.println("---------------------------------"); 
    } 
} 
public class FullLength2 { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        FleetManager manager = new FleetManager(); 
        boolean running = true; 
        while (running) { 
            System.out.println("\n--- FLEET MANAGEMENT SYSTEM ---"); 
            System.out.println("1. Add Car"); 
            System.out.println("2. Add Truck"); 
            System.out.println("3. Run Fleet Diagnostics (Polymorphism Demo)"); 
            System.out.println("4. Exit"); 
            System.out.print("Choose an option: "); 
            String choice = scanner.nextLine(); 
            switch (choice) { 
                case "1": 
                    System.out.print("Enter Model: "); 
                    String carModel = scanner.nextLine(); 
                    System.out.print("Enter Fuel Level (%): "); 
                    double carFuel = scanner.nextDouble(); 
                    System.out.print("Enter Number of Doors: "); 
                    int doors = scanner.nextInt(); 
                    scanner.nextLine(); // Clear buffer 
                    manager.addVehicle(new Car(carModel, carFuel, doors)); 
                    System.out.println(">>> Car added successfully!"); 
                    break; 
                case "2": 
                    System.out.print("Enter Model: "); 
                    String truckModel = scanner.nextLine(); 
                    System.out.print("Enter Fuel Level (%): "); 
                    double truckFuel = scanner.nextDouble(); 
                    System.out.print("Enter Payload Capacity (Tons): "); 
                    double capacity = scanner.nextDouble(); 
                    scanner.nextLine(); // Clear buffer 
                    manager.addVehicle(new Truck(truckModel, truckFuel, capacity)); 
                    System.out.println(">>> Truck added successfully!"); 
                    break; 
                case "3": 
                    manager.manageFleet(); 
                    break; 
                case "4": 
                    running = false; 
                    System.out.println("Exiting System. Goodbye!"); 
                    break; 
                default: 
                    System.out.println("Invalid option. Please try again."); 
                } 
            } 
        scanner.close(); 
    } 
} 