import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    // Company Balance (static)
    static double companyBalance = 100000;

    // Scanner (static to use in all functions)
    static Scanner scanner = new Scanner(System.in);

    // ArrayLists to Organize Data
    static ArrayList<Car> cars = new ArrayList<>(); // Stores All cars
    static ArrayList<Customer> customers = new ArrayList<>(); // Stores All Customers
    static ArrayList<Individual> individualCustomers = new ArrayList<>(); // Stores All Customers (ONLY INDIVIDUALS)
    static ArrayList<Company> companyCustomers = new ArrayList<>(); // Stores All Customers (ONLY COMPANIES)
    static ArrayList<SellContract> sellContracts = new ArrayList<>(); // Stores Sell Contracts
    static ArrayList<RentContract> rentContracts = new ArrayList<>(); // Stores Rent Contracts
    static ArrayList<Car> soldCars = new ArrayList<>(); // Stores Sold Cars

    public static void main(String[] args) {

        // Sample Cars
        Car car1 = new Car("123456", "Mercedes", "E-Class", 150.0, 45000.0, "Petrol",
                5, true, "Automatic", "Black", "2023", 5000.0, "V6", 0.55,
                true, true, true, 4, "Sedan");
        Car car2 = new Car("234567", "Toyota", "Yaris", 45.0, 12000.0, "Petrol",
                5, true, "Manual", "White", "2021", 25000.0, "V3", 0.35,
                true, true, false, 4, "Hatchback");
        Car car3 = new Car("345678", "Toyota", "Highlander", 120.0, 35000.0, "Hybrid",
                7, true, "Automatic", "Silver", "2023", 8000.0, "V6 Hybrid", 0.75,
                true, true, true, 5, "SUV");
        Car car4 = new Car("456789", "Porsche", "911", 250.0, 85000.0, "Petrol",
                2, true, "Automatic", "Red", "2024", 1000.0, "V8", 0.25,
                true, true, true, 2, "Coupe");
        Car car5 = new Car("567890", "Tesla", "Model S", 200.0, 65000.0, "Electric",
                5, true, "Automatic", "Blue", "2024", 3000.0, "Electric Motor", 0.45,
                true, true, true, 4, "Sedan");
        Car car6 = new Car("678901", "Honda", "CR-V", 95.0, 28000.0, "Petrol",
                5, true, "Automatic", "Gray", "2022", 18000.0, "V4", 0.65,
                true, true, false, 5, "SUV");
        Car car7 = new Car("789012", "BMW", "X5", 180.0, 55000.0, "Diesel",
                7, true, "Automatic", "White", "2023", 12000.0, "V8", 0.85,
                true, true, true, 5, "SUV");
        Car car8 = new Car("890123", "Ford", "F-150", 130.0, 38000.0, "Diesel",
                5, true, "Automatic", "Black", "2022", 15000.0, "V8", 1.20,
                true, true, true, 4, "Truck");

        cars.add(car1);
        cars.add(car2);
        cars.add(car3);
        cars.add(car4);
        cars.add(car5);
        cars.add(car6);
        cars.add(car7);
        cars.add(car8);

        // Sample Customers
        Individual customer1 = new Individual("CUS0000IND", "Christopher Colombus", "123 Main Street, New York",
                "0995787353", 30000, "15534247", "American", "Married", "Male", "56", "colombus@gmail.com",
                "Explorer", "00000001");
        Individual customer2 = new Individual("CUS0001IND", "Kylian Mbappe", "Paris Saint German Club, France",
                "0998877654", 200000, "123456780", "French", "Single", "Male", "23", "kylianmbappe@gmail.com",
                "Footballer", "06478834");
        Company customer3 = new Company("CUS0003COM", "Greanleaf Transport",
                "Los Angeles, California, United States", "0994565698", 790000, "Transportation", "9991223",
                "greanleaf@gmail.com", 17);

        customers.add(customer1);
        customers.add(customer2);
        customers.add(customer3);
        individualCustomers.add(customer1);
        individualCustomers.add(customer2);
        companyCustomers.add(customer3);

        while (true) {
            System.out.println("\n╔═════════════════════════════════════════════════╗");
            System.out.println("║          CAR RENTAL & SALES MANAGEMENT          ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Car Management                              ║");
            System.out.println("║  2. Customer Management                         ║");
            System.out.println("║  3. Exit Program                                ║");
            System.out.println("╚═════════════════════════════════════════════════╝");
            int Choice = getIntRange("Enter your choice: ", 1, 3);
            switch (Choice) {
                case 1:
                    carManagement();
                    break;
                case 2:
                    customerManagement();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("╔══════════════════════════════════════════════════╗");
                    System.out.println("║         THANK YOU FOR USING OUR PROGRAM!         ║");
                    System.out.println("╚══════════════════════════════════════════════════╝");
                    return;
            }
        }
    }

    // Pauses execution until user presses Enter
    private static void pressEnterToContinue() {
        scanner.nextLine();
    }

    // Gets a positive integer
    public static int getInt(String prompt) {
        System.out.print(prompt);
        int number;
        while (true) {
            try {
                number = scanner.nextInt();
                scanner.nextLine();
                if (number >= 0) {
                    return number;
                } else {
                    System.out.println("Please enter a positive number");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter an integer");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("something wnet wrong, try again");
                scanner.nextLine();
            }
        }
    }

    // Gets an integer within a specific range
    public static int getIntRange(String prompt, int min, int max) {
        System.out.print(prompt);
        int number;
        while (true) {
            try {
                number = scanner.nextInt();
                scanner.nextLine();
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max);
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter an integer");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("something wnet wrong, try again");
                scanner.nextLine();
            }
        }
    }

    // Gets a positive double
    public static double getDouble(String prompt) {
        System.out.print(prompt);
        double number;
        while (true) {
            try {
                number = scanner.nextDouble();
                scanner.nextLine();
                if (number >= 0 && number <= 10000000) {
                    return number;
                } else {
                    System.out.println("Please enter a positive number");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("something wnet wrong, try again");
                scanner.nextLine();
            }
        }
    }

    // Gets a double within a specific range
    public static double getDoubleRange(String prompt, double min, double max) {
        System.out.print(prompt);
        double number;
        while (true) {
            try {
                number = scanner.nextDouble();
                scanner.nextLine();
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max);
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("something wnet wrong, try again");
                scanner.nextLine();
            }
        }
    }

    // Gets a string with only letters and spaces
    public static String getPureString(String prompt) {
        System.out.print(prompt);
        String word;
        char[] array;
        while (true) {
            word = scanner.nextLine();
            if (word.trim().isEmpty()) {
                System.out.println("Input is empty, try again");
                continue;
            }
            array = new char[word.length()];
            for (int i = 0; i < word.length(); i++) {
                array[i] = word.charAt(i);
            }
            boolean valid = true;
            for (char letter : array) {
                if (!Character.isLetter(letter) && letter != ' ') {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                return word;
            } else {
                System.out.println("Please enter only letters and spaces");
            }
        }
    }

    // Gets a string with letters, numbers, and allowed special characters
    public static String getNumericString(String prompt) {
        System.out.print(prompt);
        String word;
        char[] array;
        while (true) {
            word = scanner.nextLine();
            if (word.trim().isEmpty()) {
                System.out.println("Input is empty, try again");
                continue;
            }
            array = new char[word.length()];
            for (int i = 0; i < word.length(); i++) {
                array[i] = word.charAt(i);
            }
            boolean valid = true;
            for (char letter : array) {
                if (!Character.isLetterOrDigit(letter) && letter != ' ' && letter != '_' && letter != '-'
                        && letter != '.') {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                return word;
            } else {
                System.out.println("Please enter only letters, spaces, numbers, (.), (_) or (-)");
            }
        }
    }

    // Gets a numeric string with exact length and range
    public static String getNumberAsStringRange(String prompt, int length, int min, int max) {
        System.out.print(prompt);
        while (true) {
            String numberString = scanner.nextLine().trim();

            if (numberString.isEmpty()) {
                System.out.println("Input is empty, try again");
                continue;
            }

            if (numberString.length() != length) {
                System.out.println("Please enter exactly " + length + " digits");
                continue;
            }

            boolean valid = true;
            for (char digit : numberString.toCharArray()) {
                if (!Character.isDigit(digit)) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Please enter only digits");
                continue;
            }

            int number = Integer.parseInt(numberString);
            if (number >= min && number <= max) {
                return numberString;
            } else {
                System.out.println("Please enter a number between " + min + " and " + max);
            }
        }
    }

    // Gets a numeric string with exact length
    public static String getNumberAsString(String prompt, int length) {
        System.out.print(prompt);
        while (true) {
            String numberStr = scanner.nextLine().trim();

            if (numberStr.isEmpty()) {
                System.out.println("Input is empty, try again");
                continue;
            }

            if (numberStr.length() != length) {
                System.out.println("Please enter exactly " + length + " digits");
                continue;
            }

            boolean valid = true;
            for (char digit : numberStr.toCharArray()) {
                if (!Character.isDigit(digit)) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Please enter only digits");
                continue;
            }
            return numberStr;
        }
    }

    // Gets a boolean (true/false)
    public static boolean getBoolean(String prompt) {
        System.out.print(prompt);
        boolean answer;
        while (true) {
            try {
                answer = scanner.nextBoolean();
                scanner.nextLine();
                return answer;
            } catch (InputMismatchException e) {
                System.out.println("Please enter true or false");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("something wnet wrong, try again");
                scanner.nextLine();
            }
        }
    }

    // Gets a valid date
    public static LocalDate getValidDate(String prompt) {
        System.out.println(prompt);
        while (true) {
            try {
                int year = getIntRange("Enter year: ", 1900, LocalDate.now().getYear());
                int month = getIntRange("Enter month: ", 1, 12);
                int day = getIntRange("Enter day: ", 1, 31);
                LocalDate date = LocalDate.of(year, month, day);
                return date;
            } catch (DateTimeException e) {
                System.out.println("Please enter a valid date.");
            } catch (Exception e) {
                System.out.println("something wnet wrong, try again");
                scanner.nextLine();
            }
        }
    }

    /*
     * ==========Customer Tiers==========
     * Bronze: 0-4 Contracts
     * Silver: 5-9 Contracts
     * Gold: 10-14 Contracts
     * Platinum: 15+ Contracts
     */

    /*
     * ==========Customer Discounts==========
     * Bronze: 0%
     * Silver: 3%
     * Gold: 5%
     * Platinum: 7%
     */

    // Sets Customer New Tier
    public static void setCustomerTier(Customer customer) {
        int contracts = customer.getNumberOfContracts();
        if (contracts >= 0 && contracts < 5) {
            customer.setTier("Bronze");
        } else if (contracts >= 5 && contracts < 10) {
            customer.setTier("Silver");
        } else if (contracts >= 10 && contracts < 15) {
            customer.setTier("Gold");
        } else if (contracts >= 15) {
            customer.setTier("Platinum");
        }
    }

    // Sets Customer New Discount Rate According to his Tier
    public static void setCustomerDiscountRate(Customer customer) {
        String tier = customer.getTier();
        switch (tier.toLowerCase()) {
            case "bronze":
                customer.setDiscountRate(0);
                break;
            case "silver":
                customer.setDiscountRate(0.03);
                break;
            case "gold":
                customer.setDiscountRate(0.05);
                break;
            case "platinum":
                customer.setDiscountRate(0.07);
                break;
        }
    }

    // ==============================Car Management==============================

    // Displays All Cars
    public static void showAllCars() {
        if (cars.isEmpty()) {
            System.out.println("\n╔═════════════════════════════════════════════════╗");
            System.out.println("║           NO CARS AVAILABLE IN SYSTEM           ║");
            System.out.println("╚═════════════════════════════════════════════════╝");
            return;
        }
        int i = 1;
        for (Car car : cars) {
            System.out.println("╔═════════════╗");
            System.out.println("║    Car " + String.format("%03d", i) + "  ║");
            System.out.println("╚═════════════╝");
            car.displayCarInfo();
            System.out.println();
            i++;
        }
    }

    // Displays Available Cars
    public static void showAvailableCars() {
        boolean found = false;
        int i = 1;
        for (Car car : cars) {
            if (car.isAvailable()) {
                System.out.println("╔═════════════╗");
                System.out.println("║    Car " + String.format("%03d", i) + "  ║");
                System.out.println("╚═════════════╝");
                car.displayCarInfo();
                System.out.println();
                found = true;
                i++;
            }
        }
        if (!found) {
            System.out.println("There are no cars available for rent now.");
        }
    }

    // Adds a new car to the system (company buys a car)
    public static void addCar() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║            ADD NEW CAR TO INVENTORY            ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("Please fill in the following details:");

        // Plate number - must be unique
        String plateNum;
        while (true) {
            plateNum = getNumberAsStringRange("Plate number (6 digits): ", 6, 0, 999999);
            boolean duplicate = false;
            for (Car car : cars) {
                if (car.getPlateNumber().equals(plateNum)) {
                    System.out.println("This plate number is already taken. Please try again.");
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                break;
            }
        }

        // Get all car details
        String brand = getNumericString("Brand: ");
        String model = getNumericString("Model: ");
        double dailyPrice = getDoubleRange("Daily Price ($30-$1000): $", 30, 1000);
        double carPrice = getDoubleRange("Sell Price ($2400-$10,000,000): $", 2400, 10000000);
        String fuelType = getPureString("Fuel Type: ");
        int numOfSeats = getIntRange("Number of seats (2-9): ", 2, 9);
        boolean AC = getBoolean("Air Conditioning (true/false): ");
        String transmission = getNumericString("Transmission: ");
        String color = getPureString("Color: ");
        String year = getNumberAsStringRange("Year (4 digits): ", 4, 1960, LocalDate.now().getYear());
        double mileage = getDouble("Mileage (KM): ");
        String engineType = getNumericString("Engine Type: ");
        double trunkCapacity = getDoubleRange("Trunk Capacity (0.2-6 m²): ", 0.2, 6);
        boolean GPS = getBoolean("GPS (true/false): ");
        boolean bluetooth = getBoolean("Bluetooth (true/false): ");
        boolean sunRoof = getBoolean("Sunroof (true/false): ");
        int numOfDoors = getIntRange("Number of Doors (2-5): ", 2, 5);
        String bodyType = getPureString("Body Type: ");

        // Check if company can afford the car
        if (companyBalance >= carPrice) {
            companyBalance -= carPrice;
            Car car = new Car(plateNum, brand, model, dailyPrice, carPrice, fuelType,
                    numOfSeats, AC, transmission, color, year, mileage,
                    engineType, trunkCapacity, GPS, bluetooth, sunRoof,
                    numOfDoors, bodyType);
            cars.add(car);
            System.out.println("\n Car added successfully! It is now available for rent.");
            System.out.println("Company Balance: $" + String.format("%.2f", companyBalance));
        } else {
            System.out.println("\n Company does not have enough money to buy this car.");
            System.out.println("Required: $" + String.format("%.2f", carPrice));
            System.out.println("Available: $" + String.format("%.2f", companyBalance));
        }
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // Removes a car from the system (company sells a car)
    public static void removeCar() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║              SELL CAR TO CUSTOMER              ║");
        System.out.println("╚════════════════════════════════════════════════╝");

        Car selectedCar = null;
        Customer selectedCustomer = null;

        // Find the car
        String plateNum = getNumberAsStringRange("Enter car plate number (6 digits): ", 6, 0, 999999);
        for (Car car : cars) {
            if (car.getPlateNumber().equals(plateNum)) {
                if (car.isAvailable()) {
                    selectedCar = car;
                    System.out.println("\nCar found:");
                    car.displayCarInfo();
                    break;
                } else {
                    System.out.println("This car is not available for sale (currently rented).");
                    System.out.println("\nPress Enter to continue.");
                    pressEnterToContinue();
                    return;
                }
            }
        }
        if (selectedCar == null) {
            System.out.println("Car not found.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Find the customer
        showAllCustomers();
        String ID = getNumericString("Enter customer ID: ");
        for (Customer customer : customers) {
            if (customer.getID().equals(ID)) {
                selectedCustomer = customer;
                System.out.println("\nCustomer found:");
                customer.displayCustomerInfo();
                break;
            }
        }
        if (selectedCustomer == null) {
            System.out.println("Customer not found.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Calculate price with discount
        double finalPrice = selectedCar.getCarSellPrice() * (1 - selectedCustomer.getDiscountRate());

        // Check if customer can afford it
        if (selectedCustomer.getCustomerBalance() < finalPrice) {
            System.out.println("\n Customer cannot afford this car.");
            System.out.println("Car price: $" + String.format("%.2f", finalPrice));
            System.out.println("Customer balance: $" + String.format("%.2f", selectedCustomer.getCustomerBalance()));
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Process the sale
        selectedCustomer.setCustomerBalance(selectedCustomer.getCustomerBalance() - finalPrice);
        selectedCustomer.myOwnedCars.add(selectedCar);
        companyBalance += finalPrice;
        cars.remove(selectedCar);
        soldCars.add(selectedCar);

        // Create and add sell contract
        SellContract contract = new SellContract("SEL" + String.format("%05d", sellContracts.size()),
                selectedCar, selectedCustomer, LocalDate.now(), finalPrice);
        sellContracts.add(contract);

        // Update customer loyalty
        selectedCustomer.setNumberOfContracts(selectedCustomer.getNumberOfContracts() + 1);
        setCustomerTier(selectedCustomer);
        setCustomerDiscountRate(selectedCustomer);

        System.out.println("\n Sale completed successfully!");
        contract.displayInfo();
        System.out.println("Company Balance: $" + String.format("%.2f", companyBalance));
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // Edits car prices (daily rental price and sell price)
    public static void editCarPrice() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║              EDIT CAR PRICES              ║");
        System.out.println("╚═══════════════════════════════════════════╝");

        String plateNum = getNumberAsStringRange("Enter car plate number (6 digits): ", 6, 0, 999999);
        boolean found = false;
        for (Car car : cars) {
            if (car.getPlateNumber().equals(plateNum)) {
                found = true;
                System.out.println("\nCurrent prices:");
                System.out.println("Daily Price: $" + String.format("%.2f", car.getDailyPrice()));
                System.out.println("Sell Price: $" + String.format("%.2f", car.getCarSellPrice()));

                double newDailyPrice = getDoubleRange("New daily price ($30-$1000): $", 30, 1000);
                double newCarPrice = getDoubleRange("New sell price ($2400-$10,000,000): $", 2400, 10000000);

                car.setDailyPrice(newDailyPrice);
                car.setCarSellPrice(newCarPrice);

                System.out.println("\n✓ Car prices updated successfully!");
                System.out.println("New Daily Price: $" + String.format("%.2f", car.getDailyPrice()));
                System.out.println("New Sell Price: $" + String.format("%.2f", car.getCarSellPrice()));
                break;
            }
        }
        if (!found) {
            System.out.println("Car not found.");
        }
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // ==============================Rental Methods==============================

    // Rent a car
    public static void rentCar() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║              RENT A CAR              ║");
        System.out.println("╚══════════════════════════════════════╝");

        // Check if any cars are available
        boolean hasAvailableCars = false;
        for (Car car : cars) {
            if (car.isAvailable()) {
                hasAvailableCars = true;
                break;
            }
        }
        if (!hasAvailableCars) {
            System.out.println("No cars available for rent at the moment.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Show available cars
        showAvailableCars();

        // Select car
        Car selectedCar = null;
        boolean found = false;
        String plateNum = getNumberAsStringRange("Enter car plate number to rent: ", 6, 0, 999999);
        for (Car car : cars) {
            if (car.getPlateNumber().equals(plateNum)) {
                if (car.isAvailable()) {
                    selectedCar = car;
                    System.out.println("\nSelected car:");
                    car.displayCarInfo();
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("Car could not be found.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }
        if (selectedCar == null) {
            System.out.println("Car is not available.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Select customer
        System.out.println("\nSelect customer:");
        System.out.println("1. Enter existing customer ID");
        System.out.println("2. Add new customer");
        int choice = getIntRange("Your choice: ", 1, 2);

        Customer selectedCustomer = null;
        if (choice == 2) {
            addCustomer();
            // After adding, we need to select again
            System.out.println("\nPlease select the newly added customer:");
            showAllCustomers();
            String ID = getNumericString("Enter customer ID: ");
            for (Customer customer : customers) {
                if (customer.getID().equals(ID)) {
                    selectedCustomer = customer;
                    break;
                }
            }
        } else {
            showAllCustomers();
            String ID = getNumericString("Enter customer ID: ");
            for (Customer customer : customers) {
                if (customer.getID().equals(ID)) {
                    selectedCustomer = customer;
                    break;
                }
            }
        }

        if (selectedCustomer == null) {
            System.out.println("Customer could not be found.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Process rental
        LocalDate startDate = LocalDate.now();
        int numOfRentDays = getIntRange("Number of days (1-30): ", 1, 30);
        double basePrice = numOfRentDays * selectedCar.getDailyPrice() * (1 - selectedCustomer.getDiscountRate());
        double deposit = 5000; // Deposit for potential damages

        // Check if customer can afford rental + deposit
        if (selectedCustomer.getCustomerBalance() < basePrice + deposit) {
            System.out.println("\n Insufficient balance.");
            System.out.println("Required: $" + String.format("%.2f", basePrice + deposit));
            System.out.println("Available: $" + String.format("%.2f", selectedCustomer.getCustomerBalance()));
            System.out.println("Note: $5,000 deposit is required for potential damages.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Hold deposit (subtract from balance)
        selectedCustomer.setCustomerBalance(selectedCustomer.getCustomerBalance() - deposit);

        // Create contract
        RentContract contract = new RentContract("REN" + String.format("%05d", rentContracts.size()),
                selectedCar, selectedCustomer, startDate, numOfRentDays);
        rentContracts.add(contract);
        selectedCar.setAvailable(false);
        selectedCustomer.myRentedCars.add(selectedCar);

        System.out.println("\n✓ Rental successful!");
        contract.displayInfo();
        System.out.println("\nImportant: $5,000 deposit held. Will be returned after car return.");
        System.out.println("Car must be returned by: " + contract.getShouldBeReturnedDate());
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // Returns a rented car and processes final payment
    public static void returnCar() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║              RETURN A CAR              ║");
        System.out.println("╚════════════════════════════════════════╝");

        RentContract selectedContract = null;
        String contractID = getNumericString("Enter Contract ID: ");

        for (RentContract contract : rentContracts) {
            if (contract.getID().equals(contractID)) {
                selectedContract = contract;
                break;
            }
        }

        if (selectedContract == null) {
            System.out.println("Contract could not be found.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Display contract details
        System.out.println("\nContract found:");
        selectedContract.displayInfo();
        System.out.println("\nCar rented:");
        selectedContract.getCar().displayCarInfo();
        System.out.println("\nCustomer:");
        selectedContract.getCustomer().displayCustomerInfo();

        // Get return date
        LocalDate returnDate;
        while (true) {
            returnDate = getValidDate("Enter return date: ");
            if (returnDate.isBefore(selectedContract.getStartDate())) {
                System.out.println("Return date cannot be before start date.");
                continue;
            }
            if (returnDate.isAfter(LocalDate.now())) {
                System.out.println("Return date cannot be in the future.");
                continue;
            }
            break;
        }

        selectedContract.setActualReturnDate(returnDate);

        // Update car mileage + number of times rented
        double additionalMileage = getDouble("Enter mileage driven while rented (KM): ");
        selectedContract.getCar().setMileage(selectedContract.getCar().getMileage() + additionalMileage);
        selectedContract.getCar().setNumberOfTimesRented(selectedContract.getCar().getNumberOfTimesRented() + 1);

        // Calculate final price
        double finalPrice = 0;
        int actualDays = (int) ChronoUnit.DAYS.between(selectedContract.getStartDate(), returnDate);
        double basePrice = actualDays * selectedContract.getCar().getDailyPrice() *
                (1 - selectedContract.getCustomer().getDiscountRate());
        selectedContract.setBasePrice(basePrice);

        // Check if returned early
        if (returnDate.isBefore(selectedContract.getShouldBeReturnedDate())) {
            System.out.println("\n Car returned early!");
            finalPrice = basePrice;
            selectedContract.setFines(0);
            selectedContract.setNumberOfLateDays(0);
        }
        // Check if returned on time
        else if (returnDate.equals(selectedContract.getShouldBeReturnedDate())) {
            System.out.println("\n Car returned on time!");
            finalPrice = basePrice;
            selectedContract.setFines(0);
            selectedContract.setNumberOfLateDays(0);
        }
        // Check if returned late
        else {
            int lateDays = (int) ChronoUnit.DAYS.between(selectedContract.getShouldBeReturnedDate(), returnDate);
            selectedContract.setNumberOfLateDays(lateDays);
            double fines = lateDays * (basePrice * 0.1); // 10% fine per late day
            selectedContract.setFines(fines);
            finalPrice = basePrice + fines;
            System.out.println("\nCar returned " + lateDays + " days late.");
            System.out.println("Late fee: $" + String.format("%.2f", fines));
        }

        // Get damage fees
        double damageFees = getDoubleRange("Enter damage fees (0-$5000): $", 0, 5000);
        selectedContract.setDamageFees(damageFees);
        finalPrice += damageFees;
        selectedContract.setFinalPrice(finalPrice);

        // Process payment
        Customer customer = selectedContract.getCustomer();
        double deposit = 5000; // The deposit held during rental

        // Customer owes finalPrice, but they already paid deposit
        double amountDue = finalPrice - deposit;

        if (amountDue < 0) {
            // Customer gets refund
            customer.setCustomerBalance(customer.getCustomerBalance() + Math.abs(amountDue));
            System.out.println("\nRefund of $" + String.format("%.2f", Math.abs(amountDue)) + " processed.");
        } else if (amountDue > 0) {
            // Customer owes additional money
            if (customer.getCustomerBalance() < amountDue) {
                System.out.println("\nCustomer doesn't have enough money to cover the full amount.");
                System.out.println("Amount due: $" + String.format("%.2f", amountDue));
                System.out.println("Available: $" + String.format("%.2f", customer.getCustomerBalance()));
                System.out.println("\nPress Enter to continue.");
                pressEnterToContinue();
                return;
            }
            customer.setCustomerBalance(customer.getCustomerBalance() - amountDue);
            System.out.println("\nPayment of $" + String.format("%.2f", amountDue) + " processed.");
        } else {
            System.out.println("\nNo additional payment required.");
            // Return the deposit (it's already been fully used)
            customer.setCustomerBalance(customer.getCustomerBalance() + deposit);
            System.out.println("Deposit of $" + String.format("%.2f", deposit) + " returned.");
        }

        // Update company balance
        companyBalance += finalPrice;

        // Update customer loyalty
        customer.setNumberOfContracts(customer.getNumberOfContracts() + 1);
        setCustomerTier(customer);
        setCustomerDiscountRate(customer);

        // Update car availability
        selectedContract.getCar().setAvailable(true);
        customer.myRentedCars.remove(selectedContract.getCar());

        // Display final contract
        System.out.println("\nRental return completed!");
        selectedContract.displayInfo();
        System.out.println("Company Balance: $" + String.format("%.2f", companyBalance));
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // ============================Customer Management============================

    // Displays all customers in the system
    public static void showAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║          NO CUSTOMERS IN SYSTEM          ║");
            System.out.println("╚══════════════════════════════════════════╝");
            return;
        }
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║            ALL CUSTOMERS IN SYSTEM            ║");
        System.out.println("╚═══════════════════════════════════════════════╝");

        int i = 1;
        for (Customer customer : customers) {
            System.out.println("╔══════════════════╗");
            System.out.println("║    Customer " + String.format("%03d", i) + "  ║");
            System.out.println("╚══════════════════╝");
            customer.displayCustomerInfo();
            System.out.println();
            i++;
        }
    }

    // Adds a new customer (Individual or Company)
    public static void addCustomer() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║             ADD NEW CUSTOMER             ║");
        System.out.println("╚══════════════════════════════════════════╝");

        int type = getIntRange("Select customer type:\n1. Individual\n2. Company\nChoice: ", 1, 2);

        if (type == 1) {
            // Individual customer
            String individualID = "CUS" + String.format("%04d", customers.size()) + "IND";
            System.out.println("Generated ID: " + individualID);

            String fullName = getPureString("Full Name: ");
            String address = getNumericString("Address: ");
            String phoneNumber = getNumberAsString("Phone Number (10 digits): ", 10);
            double balance = getDouble("Balance: $");
            String drivingLicense = getNumberAsStringRange("Driving License (8 digits): ", 8, 0, 99999999);
            String nationality = getPureString("Nationality: ");
            String maritalStatus = getPureString("Marital Status: ");
            String gender = getPureString("Gender: ");
            String age = getNumberAsStringRange("Age (18-99): ", 2, 18, 99);

            // Email validation
            String email;
            while (true) {
                System.out.print("Email (must be @gmail.com): ");
                email = scanner.nextLine();
                if (email.contains("@gmail.com") && email.length() > 10) {
                    break;
                } else {
                    System.out.println("Please enter a valid Gmail address.");
                }
            }

            String occupation = getPureString("Occupation: ");

            // National ID validation (unique)
            String nationalID;
            while (true) {
                boolean duplicate = false;
                nationalID = getNumberAsStringRange("National ID (8 digits): ", 8, 0, 99999999);
                for (Individual individual : individualCustomers) {
                    if (individual.getNationalID().equals(nationalID)) {
                        System.out.println("This National ID is already registered.");
                        duplicate = true;
                        break;
                    }
                }
                if (!duplicate) {
                    break;
                }
            }

            Individual individual = new Individual(individualID, fullName, address, phoneNumber, balance,
                    drivingLicense, nationality, maritalStatus, gender, age,
                    email, occupation, nationalID);
            customers.add(individual);
            individualCustomers.add(individual);
            System.out.println("\nIndividual customer added successfully!");
            individual.displayCustomerInfo();

        } else {
            // Company customer
            String companyID = "CUS" + String.format("%04d", customers.size()) + "COM";
            System.out.println("Generated ID: " + companyID);

            String name = getPureString("Company Name: ");
            String address = getNumericString("Address: ");
            String phoneNumber = getNumberAsString("Phone Number (10 digits): ", 10);
            double balance = getDouble("Balance: $");
            String industry = getPureString("Industry: ");
            String registrationNumber = getNumberAsStringRange("Registration Number (7 digits): ", 7, 0, 9999999);

            // Website validation
            String website;
            while (true) {
                website = getNumericString("Website: ");
                if (website.contains(".com") || website.contains(".org") ||
                        website.contains(".net") || website.contains(".io")) {
                    break;
                } else {
                    System.out.println("Please enter a valid website (must contain .com, .org, .net, or .io)");
                }
            }

            int numberOfBranches = getIntRange("Number of Branches (1-1000): ", 1, 1000);

            Company company = new Company(companyID, name, address, phoneNumber, balance,
                    industry, registrationNumber, website, numberOfBranches);
            customers.add(company);
            companyCustomers.add(company);
            System.out.println("\nCompany customer added successfully!");
            company.displayCustomerInfo();
        }
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // Edits customer information
    public static void editCustomerInfo() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           EDIT CUSTOMER INFORMATION           ║");
        System.out.println("╚═══════════════════════════════════════════════╝");

        String ID = getNumericString("Enter customer ID: ");
        Customer selectedCustomer = null;

        // Search in Individual customers
        for (Individual individual : individualCustomers) {
            if (individual.getID().equals(ID)) {
                selectedCustomer = individual;
                break;
            }
        }
        // If not found, search in Company customers
        if (selectedCustomer == null) {
            for (Company company : companyCustomers) {
                if (company.getID().equals(ID)) {
                    selectedCustomer = company;
                    break;
                }
            }
        }

        if (selectedCustomer == null) {
            System.out.println("Customer not found.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        System.out.println("\nCurrent customer information:");
        selectedCustomer.displayCustomerInfo();

        // Edit based on customer type
        if (selectedCustomer instanceof Individual) {
            Individual individual = (Individual) selectedCustomer;
            boolean finished = false;
            while (!finished) {
                System.out.println("\nWhat would you like to edit?");
                System.out.println("1. Address");
                System.out.println("2. Phone Number");
                System.out.println("3. Balance");
                System.out.println("4. Marital Status");
                System.out.println("5. Age");
                System.out.println("6. Email");
                System.out.println("7. Occupation");
                System.out.println("8. Finish Editing");

                int choice = getIntRange("Your choice: ", 1, 8);
                switch (choice) {
                    case 1:
                        String newAddress = getNumericString("New Address: ");
                        individual.setAddress(newAddress);
                        break;
                    case 2:
                        String newPhone = getNumberAsString("New Phone (10 digits): ", 10);
                        individual.setPhoneNumber(newPhone);
                        break;
                    case 3:
                        double newBalance = getDouble("New Balance: $");
                        individual.setCustomerBalance(newBalance);
                        break;
                    case 4:
                        String newStatus = getPureString("New Marital Status: ");
                        individual.setMaritalStatus(newStatus);
                        break;
                    case 5:
                        String newAge = getNumberAsStringRange("New Age (18-99): ", 2, 18, 99);
                        individual.setAge(newAge);
                        break;
                    case 6:
                        String newEmail;
                        while (true) {
                            System.out.print("New Email (@gmail.com): ");
                            newEmail = scanner.nextLine();
                            if (newEmail.contains("@gmail.com") && newEmail.length() > 10) {
                                break;
                            } else {
                                System.out.println("Please enter a valid Gmail address.");
                            }
                        }
                        individual.setEmail(newEmail);
                        break;
                    case 7:
                        String newOccupation = getPureString("New Occupation: ");
                        individual.setOccupation(newOccupation);
                        break;
                    case 8:
                        finished = true;
                        break;
                }
            }
        } else if (selectedCustomer instanceof Company) {
            Company company = (Company) selectedCustomer;
            boolean finished = false;
            while (!finished) {
                System.out.println("\nWhat would you like to edit?");
                System.out.println("1. Address");
                System.out.println("2. Phone Number");
                System.out.println("3. Balance");
                System.out.println("4. Website");
                System.out.println("5. Number of Branches");
                System.out.println("6. Finish Editing");

                int choice = getIntRange("Your choice: ", 1, 6);
                switch (choice) {
                    case 1:
                        String newAddress = getNumericString("New Address: ");
                        company.setAddress(newAddress);
                        break;
                    case 2:
                        String newPhone = getNumberAsString("New Phone (10 digits): ", 10);
                        company.setPhoneNumber(newPhone);
                        break;
                    case 3:
                        double newBalance = getDouble("New Balance: $");
                        company.setCustomerBalance(newBalance);
                        break;
                    case 4:
                        String newWebsite;
                        while (true) {
                            newWebsite = getNumericString("New Website: ");
                            if (newWebsite.contains(".com") || newWebsite.contains(".org") ||
                                    newWebsite.contains(".net") || newWebsite.contains(".io")) {
                                break;
                            } else {
                                System.out.println("Please enter a valid website.");
                            }
                        }
                        company.setWebsite(newWebsite);
                        break;
                    case 5:
                        int newBranches = getIntRange("New Number of Branches (1-1000): ", 1, 1000);
                        company.setNumberOfBranches(newBranches);
                        break;
                    case 6:
                        finished = true;
                        break;
                }
            }
        }

        System.out.println("\nCustomer information updated successfully!");
        selectedCustomer.displayCustomerInfo();
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // Removes a customer from the system
    public static void removeCustomer() {
        System.out.println("\n╔═════════════════════════════════════╗");
        System.out.println("║           REMOVE CUSTOMER           ║");
        System.out.println("╚═════════════════════════════════════╝");

        String ID = getNumericString("Enter customer ID: ");
        Customer selectedCustomer = null;

        for (Customer customer : customers) {
            if (customer.getID().equals(ID)) {
                selectedCustomer = customer;
                break;
            }
        }

        if (selectedCustomer == null) {
            System.out.println("Customer could not be found.");
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Check if customer has any rented cars
        if (!selectedCustomer.myRentedCars.isEmpty()) {
            System.out.println("Cannot remove customer. They must return all rented cars first.");
            System.out.println("Cars currently rented: " + selectedCustomer.myRentedCars.size());
            System.out.println("\nPress Enter to continue.");
            pressEnterToContinue();
            return;
        }

        // Confirm deletion
        System.out.println("\nAre you sure you want to remove this customer?");
        selectedCustomer.displayCustomerInfo();
        System.out.println("1. Yes, remove");
        System.out.println("2. No, cancel");
        int confirm = getIntRange("Your choice: ", 1, 2);

        if (confirm == 1) {
            customers.remove(selectedCustomer);
            if (selectedCustomer instanceof Individual) {
                individualCustomers.remove(selectedCustomer);
            } else if (selectedCustomer instanceof Company) {
                companyCustomers.remove(selectedCustomer);
            }
            System.out.println("\nCustomer removed successfully.");
        } else {
            System.out.println("\nOperation cancelled.");
        }
        System.out.println("\nPress Enter to continue.");
        pressEnterToContinue();
    }

    // Car Management
    public static void carManagement() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════════╗");
            System.out.println("║              CAR MANAGEMENT                      ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.println("║  1. Add Car (Buy)                                ║");
            System.out.println("║  2. Remove Car (Sell)                            ║");
            System.out.println("║  3. Show All Cars                                ║");
            System.out.println("║  4. Show Available Cars                          ║");
            System.out.println("║  5. Edit Car Prices                              ║");
            System.out.println("║  6. Rent Car                                     ║");
            System.out.println("║  7. Return Car                                   ║");
            System.out.println("║  8. Return to Main Menu                          ║");
            System.out.println("╚══════════════════════════════════════════════════╝");

            int choice = getIntRange("Enter your choice: ", 1, 8);
            switch (choice) {
                case 1:
                    addCar();
                    break;
                case 2:
                    removeCar();
                    break;
                case 3:
                    showAllCars();
                    System.out.println("\nPress Enter to continue.");
                    pressEnterToContinue();
                    break;
                case 4:
                    showAvailableCars();
                    System.out.println("\nPress Enter to continue.");
                    pressEnterToContinue();
                    break;
                case 5:
                    editCarPrice();
                    break;
                case 6:
                    rentCar();
                    break;
                case 7:
                    returnCar();
                    break;
                case 8:
                    return;
            }
        }
    }

    // Customer Managment
    public static void customerManagement() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════════╗");
            System.out.println("║            CUSTOMER MANAGEMENT                   ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.println("║  1. Show All Customers                           ║");
            System.out.println("║  2. Edit Customer Information                    ║");
            System.out.println("║  3. Add Customer                                 ║");
            System.out.println("║  4. Remove Customer                              ║");
            System.out.println("║  5. Return to Main Menu                          ║");
            System.out.println("╚══════════════════════════════════════════════════╝");

            int choice = getIntRange("Enter your choice: ", 1, 5);
            switch (choice) {
                case 1:
                    showAllCustomers();
                    System.out.println("\nPress Enter to continue.");
                    pressEnterToContinue();
                    break;
                case 2:
                    editCustomerInfo();
                    break;
                case 3:
                    addCustomer();
                    break;
                case 4:
                    removeCustomer();
                    break;
                case 5:
                    return;
            }
        }
    }
}