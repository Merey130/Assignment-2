import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class FleetApp {
    private List<Vehicle> vehicles;
    private Scanner scanner;
    public FleetApp() {
        vehicles = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    public void run() {
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n Fleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fees");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");
            System.out.print("Your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    printAllVehicles();
                    break;
                case 2:
                    addNewCar();
                    break;
                case 3:
                    addNewBus();
                    break;
                case 4:
                    showTotalInsurance();
                    break;
                case 5:
                    showOldVehicles();
                    break;
                case 6:
                    performServiceForAll();
                    break;
                case 7:
                    isRunning = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet.");
        } else {
            for (int i = 0; i < vehicles.size(); i++) {
                System.out.println(vehicles.get(i).toString());
            }
        }
    }
    private void addNewCar() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Number of doors: ");
        int doors = scanner.nextInt();
        Car newCar = new Car(model, year, price, doors);
        vehicles.add(newCar);
        System.out.println("Car added!");
    }
    private void addNewBus() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Passenger capacity: ");
        int capacity = scanner.nextInt();
        Bus newBus = new Bus(model, year, price, capacity);
        vehicles.add(newBus);
        System.out.println("Bus added!");
    }
    private void showTotalInsurance() {
        double total = 0;
        for (int i = 0; i < vehicles.size(); i++) {
            total += vehicles.get(i).calculateInsuranceFee();
        }
        System.out.println("Total yearly insurance fees: " + total);
    }
    private void showOldVehicles() {
        System.out.print("Enter current year: ");
        int currentYear = scanner.nextInt();
        System.out.print("Enter N (years): ");
        int n = scanner.nextInt();
        boolean found = false;
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v.getAge(currentYear) > n) {
                System.out.println(v.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles older than " + n + " years.");
        }
    }
    private void performServiceForAll() {
        System.out.println("Starting service...");
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v instanceof Servicable) {
                Servicable s = (Servicable) v;
                s.performService();
            }
        }
    }

}