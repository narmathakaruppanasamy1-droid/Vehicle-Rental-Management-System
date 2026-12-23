
import java.util.*;
import java.time.LocalDate;

class RentalService {
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private int bookingCounter = 1;

    public void addVehicle(Vehicle v) {
        for (Vehicle existing : vehicles) {
            if (existing.getRegistrationNumber().equalsIgnoreCase(v.getRegistrationNumber())) {
                throw new IllegalArgumentException("Registration number '" +
                        v.getRegistrationNumber() + "' already exists!");
            }

            if (existing.getVehicleId().equalsIgnoreCase(v.getVehicleId())) {
                throw new IllegalArgumentException("Vehicle ID '" +
                        v.getVehicleId() + "' already exists!");
            }
        }
        vehicles.add(v);
    }

    public void addCustomer(Customer c) {
        for (Customer existing : customers) {
            if (existing.getCustomerId().equalsIgnoreCase(c.getCustomerId())) {
                throw new IllegalArgumentException("Customer ID '" +
                        c.getCustomerId() + "' already exists!");
            }
        }
        customers.add(c);
    }

    public List<Vehicle> getAllVehicles() { return vehicles; }
    public List<Customer> getAllCustomers() { return customers; }
    public List<Booking> getAllBookings() { return bookings; }

    public Vehicle findVehicleById(String id) {
        return vehicles.stream()
                .filter(v -> v.getVehicleId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }

    public Customer findCustomerById(String id) {
        return customers.stream()
                .filter(c -> c.getCustomerId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }

    public Booking findBookingById(String id) {
        return bookings.stream()
                .filter(b -> b.getBookingId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }

    public List<Vehicle> searchAvailable(String category, LocalDate start, LocalDate end) {
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("End date must be after or equal to start date.");
        }

        List<Vehicle> result = new ArrayList<>();

        for (Vehicle v : vehicles) {
            if (!category.equalsIgnoreCase("ALL") &&
                    !v.getCategory().equalsIgnoreCase(category)) {
                continue;
            }

            if (!hasOverlap(v, start, end)) {
                result.add(v);
            }
        }

        return result;
    }

    private boolean hasOverlap(Vehicle v, LocalDate start, LocalDate end) {
        for (Booking b : bookings) {
            if (b.getVehicle().getVehicleId().equalsIgnoreCase(v.getVehicleId()) &&
                    b.overlapsWith(start, end)) {
                return true;
            }
        }
        return false;
    }

    public Invoice createBooking(String customerId, String vehicleId,
                                 LocalDate start, LocalDate end) {

        Customer c = findCustomerById(customerId);
        Vehicle v = findVehicleById(vehicleId);

        if (c == null) throw new IllegalArgumentException("Customer not found.");
        if (v == null) throw new IllegalArgumentException("Vehicle not found.");

        if (end.isBefore(start)) {
            throw new IllegalArgumentException("End date must be after or equal to start date.");
        }

        if (hasOverlap(v, start, end)) {
            throw new IllegalStateException(
                    "Conflict! This vehicle already has a confirmed booking during these dates.");
        }

        String bookingId = "B" + (bookingCounter++);

        Booking booking = new Booking(bookingId, c, v, start, end);

        v.markAsRented();
        bookings.add(booking);

        return new Invoice(booking, 0, "N/A");
    }

    public Invoice returnVehicle(String bookingId, String condition,
                                 double extraCharge) {

        Booking b = findBookingById(bookingId);

        if (b == null) {
            throw new IllegalArgumentException("Booking not found.");
        }

        b.markReturned();
        b.getVehicle().markAsAvailable();

        return new Invoice(b, extraCharge, condition);
    }
}
