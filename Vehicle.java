
abstract class Vehicle {
    private String vehicleId;
    private String registrationNumber;
    private String brand;
    private String model;
    private double dailyRate;
    private boolean available = true;

    public Vehicle(String vehicleId, String registrationNumber, String brand, String model, double dailyRate) {
        if (dailyRate < 0) {
            throw new IllegalArgumentException("Rental rate cannot be negative.");
        }
        this.vehicleId = vehicleId;
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
    }

    public abstract String getCategory();
    public abstract double calculateRentalCharge(long days);
    public abstract double getRequiredDeposit();
    public abstract String getSpecificDetails();

    public void markAsRented() {
        if (!available) {
            throw new IllegalStateException("Vehicle is already rented.");
        }
        this.available = false;
    }

    public void markAsAvailable() {
        this.available = true;
    }

    public String getVehicleId() { return vehicleId; }
    public String getRegistrationNumber() { return registrationNumber; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getDailyRate() { return dailyRate; }
    public boolean isAvailable() { return available; }

    @Override
    public String toString() {
        return String.format("[%s] %-4s | Reg: %-10s | %-13s %-11s | Rate: ₹%7.2f/day | %-18s | Status: %s",
                vehicleId, getCategory(), registrationNumber, brand, model, dailyRate,
                getSpecificDetails(), available ? "AVAILABLE" : "RENTED");
    }
}
