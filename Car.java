public class Car {

    // Base fields
    private String plateNumber;
    private String brand;
    private String model;
    private String color;
    private String year;
    private boolean available;

    // Prices
    private double dailyPrice;
    private double carSellPrice;

    // Additional Info
    private String fuelType;
    private int numberOfSeats;
    private boolean AC;
    private String transmission;
    private String engineType;
    private double trunkCapacity;
    private boolean hasGPS;
    private boolean hasBluetooth;
    private boolean hasSunroof;
    private int numberOfDoors;
    private String bodyType;

    // Usage
    private int numberOfTimesRented;
    private double mileage;

    // Constructor
    Car(String plateNumber, String brand, String model, double dailyPrice, double carSellPrice, String fuelType,
            int numberOfSeats, boolean AC, String transmission, String color, String year, double mileage,
            String engineType, double trunkCapacity, boolean hasGPS, boolean hasBluetooth, boolean hasSunroof,
            int numberOfDoors, String bodyType) {

        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.available = true; // New Car >>> Available
        this.dailyPrice = dailyPrice;
        this.carSellPrice = carSellPrice;
        this.fuelType = fuelType;
        this.numberOfSeats = numberOfSeats;
        this.AC = AC;
        this.transmission = transmission;
        this.color = color;
        this.year = year;
        this.mileage = mileage;
        this.engineType = engineType;
        this.trunkCapacity = trunkCapacity;
        this.hasGPS = hasGPS;
        this.hasBluetooth = hasBluetooth;
        this.hasSunroof = hasSunroof;
        this.numberOfDoors = numberOfDoors;
        this.bodyType = bodyType;
        this.numberOfTimesRented = 0; // New Car >>> It Has Not Been Rented
    }

    // Getters
    public String getPlateNumber() {
        return plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public double getCarSellPrice() {
        return carSellPrice;
    }

    public String getFuelType() {
        return fuelType;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public boolean hasAC() {
        return AC;
    }

    public String getTransmission() {
        return transmission;
    }

    public String getColor() {
        return color;
    }

    public String getYear() {
        return year;
    }

    public double getMileage() {
        return mileage;
    }

    public String getEngineType() {
        return engineType;
    }

    public double getTrunkCapacity() {
        return trunkCapacity;
    }

    public boolean getHasGPS() {
        return hasGPS;
    }

    public boolean getHasBluetooth() {
        return hasBluetooth;
    }

    public boolean getHasSunroof() {
        return hasSunroof;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public String getBodyType() {
        return bodyType;
    }

    public int getNumberOfTimesRented() {
        return numberOfTimesRented;
    }

    // Setters
    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public void setCarSellPrice(double carSellPrice) {
        this.carSellPrice = carSellPrice;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public void setAC(boolean AC) {
        this.AC = AC;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public void setTrunkCapacity(double trunkCapacity) {
        this.trunkCapacity = trunkCapacity;
    }

    public void setHasGPS(boolean hasGPS) {
        this.hasGPS = hasGPS;
    }

    public void setHasBluetooth(boolean hasBluetooth) {
        this.hasBluetooth = hasBluetooth;
    }

    public void setHasSunroof(boolean hasSunroof) {
        this.hasSunroof = hasSunroof;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public void setBodyType(String bodyType) {
        this.bodyType = bodyType;
    }

    public void setNumberOfTimesRented(int numberOfTimesRented) {
        this.numberOfTimesRented = numberOfTimesRented;
    }

    // Displays Car Info
    public void displayCarInfo() {
        System.out.println("Plate Number:              s" + this.plateNumber);
        System.out.println("Brand:                     " + this.brand);
        System.out.println("Model:                     " + this.model);
        System.out.println("Availability:              " + this.available);
        System.out.println("Daily Price:               $" + this.dailyPrice);
        System.out.println("Car Price for Sell:        $" + this.carSellPrice);
        System.out.println("Fuel Type:                 " + this.fuelType);
        System.out.println("Number of Seats:           " + this.numberOfSeats);
        System.out.println("Air Condition:             " + (this.AC ? "Available" : "Not Available"));
        System.out.println("Transmission:              " + this.transmission);
        System.out.println("Color:                     " + this.color);
        System.out.println("Year:                      " + this.year);
        System.out.println("Mileage:                   " + this.mileage + " KM");
        System.out.println("Engine Type:               " + this.engineType);
        System.out.println("Trunk Capacity:            " + this.trunkCapacity + " SquareMeters");
        System.out.println("GPS:                       " + (this.hasGPS ? "Available" : "Not Available"));
        System.out.println("Bluetooth:                 " + (this.hasBluetooth ? "Available" : "Not Available"));
        System.out.println("Sunroof:                   " + (this.hasSunroof ? "Available" : "Not Available"));
        System.out.println("NUmber of Doors:           " + this.numberOfDoors);
        System.out.println("Body Type:                 " + this.bodyType);
        System.out.println("Number of Times Rented:    " + this.numberOfTimesRented);
    }
}