import java.util.ArrayList;

public abstract class Customer {

    // Base fields
    private String ID;

    // Additional Info
    private String fullName;
    private String address;
    private String phoneNumber;

    // Usage
    private double discountRate;
    private String tier;
    private int numberOfContracts;
    private double customerBalance;

    // Customer's Cars
    public ArrayList<Car> myOwnedCars = new ArrayList<>();
    public ArrayList<Car> myRentedCars = new ArrayList<>();

    // Constructor
    Customer(String ID, String fullName, String address, String phoneNumber, double customerBalance) {
        this.ID = ID;
        this.tier = "Bronze"; // Default tier
        this.fullName = fullName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.discountRate = 0; // Customer is new & Tier is Bronze >>> Discount Percentage is 0
        this.numberOfContracts = 0; // Customer is new >>> 0 contracts
        this.customerBalance = customerBalance;
    }

    // Getters
    public String getID() {
        return ID;
    }

    public String getTier() {
        return tier;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public int getNumberOfContracts() {
        return numberOfContracts;
    }

    public double getCustomerBalance() {
        return customerBalance;
    }

    // Setters
    public void setID(String ID) {
        this.ID = ID;
    }

    public void setTier(String tier) {
        this.tier = tier;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public void setNumberOfContracts(int numberOfContrats) {
        this.numberOfContracts = numberOfContrats;
    }

    public void setCustomerBalance(double balance) {
        this.customerBalance = balance;
    }

    // Displays Customer Info (Each Child has a different method)
    public abstract void displayCustomerInfo();
}