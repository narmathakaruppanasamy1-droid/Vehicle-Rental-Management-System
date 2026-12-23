
class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String licenseNumber;

    public Customer(String customerId, String name, String phone, String licenseNumber) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getLicenseNumber() { return licenseNumber; }

    @Override
    public String toString() {
        return String.format("[%s] %-15s | Phone: %-10s | DL: %s",
                customerId, name, phone, licenseNumber);
    }
}
