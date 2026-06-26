import java.time.LocalDate;

public class RentContract {

    // Base Fields
    private String ID;
    private Car car;
    private Customer customer;

    // Info Set at Rent
    private LocalDate startDate;
    private int numberOfRentDays;
    private double basePrice;
    private LocalDate shouldBeReturnedDate;

    // Info Set at Return
    private double fines;
    private double damageFees;
    private double finalPrice;
    private LocalDate actualReturnDate;
    private int numberOfLateDays;

    // Constuctor
    public RentContract(String ID, Car car, Customer customer, LocalDate startDate,
            int numberOfRentDays) {
        this.ID = ID;
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.numberOfRentDays = numberOfRentDays;
        this.shouldBeReturnedDate = startDate.plusDays(numberOfRentDays);
        this.basePrice = car.getDailyPrice() * numberOfRentDays;
        this.fines = 0; // Set After Returning the Car
        this.damageFees = 0; // Set After Returning the Car
        this.finalPrice = 0; // Set After Returning the Car
        this.actualReturnDate = null; // Set After Returning the Car
        this.numberOfLateDays = 0; // Set After Returning the Car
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getNumberOfRentDays() {
        return numberOfRentDays;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getFines() {
        return fines;
    }

    public double getDamageFees() {
        return damageFees;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public LocalDate getShouldBeReturnedDate() {
        return shouldBeReturnedDate;
    }

    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }

    public int getNumberOfLateDays() {
        return numberOfLateDays;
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

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setNumberOfRentDays(int numberOfRentDays) {
        this.numberOfRentDays = numberOfRentDays;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void setFines(double fines) {
        this.fines = fines;
    }

    public void setDamageFees(double damageFees) {
        this.damageFees = damageFees;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public void setShouldBeReturnedDate(LocalDate shouldBeReturnedDate) {
        this.shouldBeReturnedDate = shouldBeReturnedDate;
    }

    public void setActualReturnDate(LocalDate actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public void setNumberOfLateDays(int numberOfLateDays) {
        this.numberOfLateDays = numberOfLateDays;
    }

    // Displays Contract Info
    public void displayInfo() {
        System.out.println("Contract ID:                            " + ID);
        System.out.println("Car:                                    " + car.getYear() + " " + car.getBrand() + " "
                + car.getModel());
        System.out.println("Rent Start Day:                         " + startDate);
        System.out.println("Should Be Returned Date:                " + shouldBeReturnedDate);
        System.out.println("Actual Return Date:                     " + actualReturnDate);
        System.out.println(
                "Base Price With Discount (%" + customer.getDiscountRate() * 100 + "):         $ " + basePrice);
        System.out.println("Fines:                                  " + fines);
        System.out.println("Damage Fees:                            " + damageFees);
        System.out.println("Number of Late Days:                    " + numberOfLateDays);
        System.out.println("Total:                                  $" + finalPrice);
    }
}