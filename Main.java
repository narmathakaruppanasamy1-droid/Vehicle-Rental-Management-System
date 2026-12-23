
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final RentalService service = new RentalService();

    public static void main(String[] args) {
        seedSampleData();

        while (true) {
            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT SYSTEM =====");
            System.out.println("1. View All Vehicles");
            System.out.println("2. Register New Vehicle (Car / Bike)");
            System.out.println("3. View All Customers");
            System.out.println("4. Register New Customer");
            System.out.println("5. Search Available Vehicles by Date");
            System.out.println("6. Create Rental Booking");
            System.out.println("7. Return Vehicle & Generate Final Bill");
            System.out.println("8. View All Bookings");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            try {
                switch (choice) {
                    case 1 -> listVehicles();
                    case 2 -> registerVehicle();
                    case 3 -> listCustomers();
                    case 4 -> registerCustomer();
                    case 5 -> searchVehicles();
                    case 6 -> bookVehicle();
                    case 7 -> returnVehicle();
                    case 8 -> listBookings();
                    case 9 -> {
                        System.out.println("Exiting system. Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please select 1-9.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    private static void seedSampleData() {
        service.addVehicle(new Car("V1", "TN38AB1234", "Hyundai", "i20", 1500, 5, "Petrol"));
        service.addVehicle(new Car("V2", "TN38CD5678", "Toyota", "Innova", 2800, 7, "Diesel"));
        service.addVehicle(new Bike("V3", "TN38EF9012", "Royal Enfield", "Classic 350", 800, 350));
        service.addVehicle(new Bike("V4", "TN38GH3456", "Honda", "Activa", 400, 110));

        service.addCustomer(new Customer("C1", "Arun Kumar", "9876543210", "TN38-2021-001122"));
    }

    private static void listVehicles() {
        System.out.println("\n--- Vehicle Inventory ---");

        if (service.getAllVehicles().isEmpty()) {
            System.out.println("No vehicles registered.");
        } else {
            service.getAllVehicles().forEach(System.out::println);
        }
    }

    private static void listCustomers() {
        System.out.println("\n--- Registered Customers ---");

        if (service.getAllCustomers().isEmpty()) {
            System.out.println("No customers registered.");
        } else {
            service.getAllCustomers().forEach(System.out::println);
        }
    }

    private static void listBookings() {
        System.out.println("\n--- All Bookings ---");

        if (service.getAllBookings().isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            service.getAllBookings().forEach(System.out::println);
        }
    }

    private static void registerVehicle() {
        System.out.print("Type (1=Car, 2=Bike): ");
        int type = readInt();

        if (type != 1 && type != 2) {
            System.out.println("Invalid vehicle type.");
            return;
        }

        System.out.print("Vehicle ID (e.g. V5): ");
        String id = sc.nextLine().trim();

        System.out.print("Registration Number: ");
        String reg = sc.nextLine().trim();

        System.out.print("Brand: ");
        String brand = sc.nextLine().trim();

        System.out.print("Model: ");
        String model = sc.nextLine().trim();

        System.out.print("Daily Rate: ");
        double rate = readDouble();

        if (type == 1) {
            System.out.print("Seating Capacity: ");
            int seats = readInt();

            System.out.print("Fuel Type (Petrol/Diesel/EV): ");
            String fuel = sc.nextLine().trim();

            service.addVehicle(new Car(id, reg, brand, model, rate, seats, fuel));
        } else {
            System.out.print("Engine CC: ");
            int cc = readInt();

            service.addVehicle(new Bike(id, reg, brand, model, rate, cc));
        }

        System.out.println("Vehicle registered successfully!");
    }

    private static void registerCustomer() {
        System.out.print("Customer ID (e.g. C2): ");
        String id = sc.nextLine().trim();

        System.out.print("Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();

        System.out.print("Driving License No: ");
        String dl = sc.nextLine().trim();

        service.addCustomer(new Customer(id, name, phone, dl));

        System.out.println("Customer registered successfully!");
    }

    private static void searchVehicles() {
        System.out.print("Category (Car / Bike / ALL): ");
        String cat = sc.nextLine().trim();

        LocalDate start = readDate("Start Date (YYYY-MM-DD): ");
        LocalDate end = readDate("End Date (YYYY-MM-DD): ");

        List<Vehicle> available = service.searchAvailable(cat, start, end);

        System.out.println("\n--- Available Vehicles ---");

        if (available.isEmpty()) {
            System.out.println("No available vehicles found for the selected criteria.");
        } else {
            available.forEach(System.out::println);
        }
    }

    private static void bookVehicle() {
        listCustomers();

        System.out.print("Enter Customer ID: ");
        String custId = sc.nextLine().trim();

        listVehicles();

        System.out.print("Enter Vehicle ID: ");
        String vehId = sc.nextLine().trim();

        LocalDate start = readDate("Start Date (YYYY-MM-DD): ");
        LocalDate end = readDate("End Date (YYYY-MM-DD): ");

        Invoice invoice = service.createBooking(custId, vehId, start, end);

        System.out.println("Booking confirmed!");
        invoice.printSummary(false);
    }

    private static void returnVehicle() {
        listBookings();

        System.out.print("Enter Booking ID (e.g. B1): ");
        String bId = sc.nextLine().trim();

        System.out.print("Return Condition (e.g. Good / Minor scratch): ");
        String cond = sc.nextLine().trim();

        System.out.print("Additional Charge (0 if none): ");
        double extra = readDouble();

        Invoice finalInvoice = service.returnVehicle(bId, cond, extra);

        System.out.println("Vehicle returned successfully!");
        finalInvoice.printSummary(true);
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid amount: ");
            }
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }
}
