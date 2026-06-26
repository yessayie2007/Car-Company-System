import java.time.LocalDate;

public class SellContract {
    private String ID;
    private Car car;
    private Customer customer;
    private LocalDate date;
    private double price;

    public SellContract(String ID, Car car, Customer customer, LocalDate date, double price) {
        this.ID = ID;
        this.car = car;
        this.customer = customer;
        this.date = date;
        this.price = price;
    }

    // Getters
    public String getID() {
        return ID;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getPrice() {
        return price;
    }

    // Setters
    public void setID(String ID) {
        this.ID = ID;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Displays Contract Info
    public void displayInfo() {
        System.out.println("Contract ID:                           " + ID);
        System.out.println("Car:                                   " + car.getYear() + " " + car.getBrand() + " "
                + car.getModel());
        System.out.println(
                "Price With Discount (" + customer.getDiscountRate() * 100 + "):               $" + getPrice());
        System.out.println("Date:                                  " + date);
    }
}