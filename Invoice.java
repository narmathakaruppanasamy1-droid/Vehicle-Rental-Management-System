
class Invoice {
    private Booking booking;
    private double rentalFee;
    private double deposit;
    private double extraCharge;
    private String returnCondition;

    public Invoice(Booking booking, double extraCharge, String returnCondition) {
        if (extraCharge < 0) {
            throw new IllegalArgumentException("Additional charge cannot be negative.");
        }

        this.booking = booking;
        this.rentalFee = booking.getVehicle().calculateRentalCharge(booking.getRentalDays());
        this.deposit = booking.getVehicle().getRequiredDeposit();
        this.extraCharge = extraCharge;
        this.returnCondition = returnCondition;
    }

    public void printSummary(boolean isFinal) {
        System.out.println("\n================ " +
                (isFinal ? "FINAL BILL SUMMARY" : "BOOKING INVOICE") +
                " ================");

        System.out.println("Booking ID   : " + booking.getBookingId());
        System.out.println("Customer     : " + booking.getCustomer().getName());

        System.out.println("Vehicle      : " +
                booking.getVehicle().getBrand() + " " +
                booking.getVehicle().getModel() +
                " (" + booking.getVehicle().getCategory() + ")");

        System.out.println("Duration     : " +
                booking.getStartDate() + " to " +
                booking.getEndDate() +
                " (" + booking.getRentalDays() + " days)");

        System.out.printf("Rental Fee   : ₹%.2f%n", rentalFee);
        System.out.printf("Deposit      : ₹%.2f%n", deposit);

        if (isFinal) {
            System.out.println("Condition    : " + returnCondition);
            System.out.printf("Extra Charge : ₹%.2f%n", extraCharge);

            System.out.printf("FINAL TOTAL  : ₹%.2f (Deposit adjusted/refunded separately)%n",
                    (rentalFee + extraCharge));
        } else {
            System.out.printf("AMOUNT DUE   : ₹%.2f (Fee + Refundable Deposit)%n",
                    (rentalFee + deposit));
        }

        System.out.println("=====================================================\n");
    }
}
