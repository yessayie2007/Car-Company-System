
# 🚗 Car Company Management System

A Java-based console application designed to manage a car company's daily operations, including car inventory, customer management, car rentals, and vehicle sales.

The system provides an organized way to handle rental and sales transactions, manage customer accounts, track company finances, and reward loyal customers through a tier-based discount system.

## ✨ Features

### 🚘 Car Management
- Add new cars to the company's inventory.
- Remove cars from the inventory.
- Display all cars and available cars.
- Update daily rental and selling prices.
- Store detailed vehicle information, including brand, model, year, color, mileage, fuel type, transmission, and additional features.
- Track car availability and rental history.

### 👥 Customer Management
- Support two types of customers:
  - Individual customers.
  - Company customers.
- Manage customer information and account balances.
- Track customer-owned and rented vehicles.
- Monitor customer contracts and loyalty status.

### 🔑 Car Rental Management
- Rent available vehicles.
- Generate rental contracts.
- Calculate rental costs based on rental duration.
- Require a $5,000 security deposit.
- Process vehicle returns.
- Calculate late return fees (10% of the base rental price per late day).
- Handle additional damage fees.
- Process final payments and deposit adjustments.
- Automatically update vehicle availability.

### 💰 Car Sales Management
- Sell available vehicles to registered customers.
- Generate sales contracts.
- Apply customer loyalty discounts.
- Update customer and company balances.
- Transfer sold vehicles to the customer's ownership.
- Maintain records of completed sales.

### ⭐ Customer Loyalty System

The system includes four customer loyalty levels based on the number of completed contracts.

| Tier | Completed Contracts | Discount |
|---|---:|---:|
| Bronze | 0–4 | 0% |
| Silver | 5–9 | 3% |
| Gold | 10–14 | 5% |
| Platinum | 15+ | 7% |

Customer tiers and discount rates are updated automatically when a contract is completed.

### 🛡️ Input Validation
- Validate numeric inputs.
- Validate strings and other user entries.
- Check numeric ranges.
- Prevent duplicate car plate numbers.
- Validate dates.
- Handle invalid input using exception handling.

## 🏗️ Project Structure

The project consists of seven Java source files:

```text
Car-Company-System/
│
├── Car.java
├── Customer.java
├── Individual.java
├── Company.java
├── RentContract.java
├── SellContract.java
└── Main.java
```

### 📂 Class Responsibilities

| File | Description |
|---|---|
| `Car.java` | Represents a vehicle and manages its properties, availability, and information. |
| `Customer.java` | Base class containing shared customer information and account details. |
| `Individual.java` | Represents an individual customer. |
| `Company.java` | Represents a company customer. |
| `RentContract.java` | Represents a vehicle rental contract and its related information. |
| `SellContract.java` | Represents a vehicle sales contract. |
| `Main.java` | Contains the main application logic, menus, operations, and sample data. |

## ⚙️ Technologies Used

- **Java** – Main programming language.
- **Object-Oriented Programming (OOP)** – Classes, objects, inheritance, and encapsulation.
- **Java Collections** – ArrayLists for managing cars, customers, and contracts.
- **Java Exception Handling** – Handling invalid inputs and runtime exceptions.
- **Java Time API** – Managing rental dates and return deadlines.
- **Java Scanner** – Reading user input through the console.

## 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

- Java Development Kit (JDK 8 or later).
- A Java-compatible IDE (IntelliJ IDEA, Eclipse, or VS Code), or a terminal.

## 💡 How It Works

The application starts with predefined sample cars and customer data.

Users can interact with the console-based system to manage the company's operations.

The main workflow includes:

1. Managing the car inventory.
2. Registering and managing customers.
3. Renting available vehicles.
4. Processing vehicle returns and payments.
5. Selling vehicles.
6. Generating and managing rental and sales contracts.
7. Tracking company and customer balances.
8. Updating customer loyalty tiers and discounts.

## 📌 Important Notes

- The application is console-based and does not require a graphical interface.
- Sample data is initialized when the application starts.
- Data is maintained in memory using Java collections; it is not automatically saved to a database or permanent storage.
- All operations are handled through the Java application.

## 🎯 Project Objectives

This project demonstrates practical applications of:

- Object-Oriented Programming principles.
- Inheritance and encapsulation.
- Class relationships and object interaction.
- ArrayList-based data management.
- Business logic implementation.
- Financial transaction calculations.
- Date and time handling.
- Input validation and exception handling.

## 👨‍💻 Author

**Yessayie**

GitHub: [@yessayie2007](https://github.com/yessayie2007)

## 📄 License

No license has currently been specified for this project.
