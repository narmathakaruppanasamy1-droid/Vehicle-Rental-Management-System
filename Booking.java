
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Booking {
    private String bookingId;
    private Customer customer;
    private Vehicle vehicle;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public Booking(String bookingId, Customer customer, Vehicle vehicle, LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }

        this.bookingId = bookingId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "CONFIRMED";
    }

    public boolean overlapsWith(LocalDate newStart, LocalDate newEnd) {
        if (!status.equals("CONFIRMED")) return false;
        return !startDate.isAfter(newEnd) && !endDate.isBefore(newStart);
    }

    public long getRentalDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    public void markReturned() {
        if (!status.equals("CONFIRMED")) {
            throw new IllegalStateException("Only an active booking can be returned.");
        }
        this.status = "RETURNED";
    }

    public String getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Vehicle getVehicle() { return vehicle; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("[%s] %s | %s (%s) | %s to %s (%d days) | Status: %s",
                bookingId, customer.getName(),
                vehicle.getBrand() + " " + vehicle.getModel(),
                vehicle.getVehicleId(), startDate, endDate,
                getRentalDays(), status);
    }
}
