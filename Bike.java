
class Bike extends Vehicle {
    private int engineCC;

    public Bike(String id, String regNo, String brand, String model, double dailyRate, int engineCC) {
        super(id, regNo, brand, model, dailyRate);
        this.engineCC = engineCC;
    }

    @Override
    public String getCategory() {
        return "Bike";
    }

    @Override
    public double calculateRentalCharge(long days) {
        return getDailyRate() * days;
    }

    @Override
    public double getRequiredDeposit() {
        return 1000.0;
    }

    @Override
    public String getSpecificDetails() {
        return engineCC + "cc";
    }
}
