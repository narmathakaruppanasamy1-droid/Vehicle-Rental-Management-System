
class Car extends Vehicle {
    private int seatingCapacity;
    private String fuelType;

    public Car(String id, String regNo, String brand, String model, double dailyRate, int seatingCapacity, String fuelType) {
        super(id, regNo, brand, model, dailyRate);
        this.seatingCapacity = seatingCapacity;
        this.fuelType = fuelType;
    }

    @Override
    public String getCategory() {
        return "Car";
    }

    @Override
    public double calculateRentalCharge(long days) {
        return (getDailyRate() + 300.0) * days;
    }

    @Override
    public double getRequiredDeposit() {
        return 5000.0;
    }

    @Override
    public String getSpecificDetails() {
        return seatingCapacity + " Seats, " + fuelType;
    }
}
