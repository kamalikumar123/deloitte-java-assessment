# Order Management System

## Description
Java console-based order management system for coding assessment. This application provides a simple command-line interface for managing orders with basic CRUD operations.

## Author Information
- **Full Name:** Kamali K
- **Email ID:** kamalikumarvidhya@gmail.com
- **College Name:** K.S.R College of Engineering
- **Selected Skill Track:** Java & API Development

## Features
- Add new orders with product details
- View all existing orders
- Calculate total value of all orders
- Search for specific orders by ID
- Menu-driven console interface

## Technical Details
- **Language:** Java
- **Data Structure:** ArrayList for storing Order objects
- **Input Handling:** Scanner for user input
- **Class Structure:** 
  - `Order` class with fields: id, productName, quantity, price
  - `Main` class containing the main application logic

## How to Run
1. Compile the Java file:
   ```bash
   javac Main.java
   ```
2. Run the application:
   ```bash
   java Main
   ```

## Usage
1. Run the program and follow the menu prompts
2. Choose from the following options:
   - Add a new order (requires product name, quantity, and price)
   - View all orders (displays all stored orders)
   - Calculate total order value (sums up all order values)
   - Search order by ID (finds a specific order)
   - Exit the application

## Order Class Structure
```java
class Order {
    private int id;           // Unique order identifier
    private String productName; // Name of the product
    private int quantity;     // Number of units
    private double price;     // Price per unit
}
```

## Sample Output
```
=== Order Management System ===

--- Menu ---
1. Add a new order
2. View all orders
3. Calculate total order value
4. Search order by ID
5. Exit
Enter your choice (1-5): 1

--- Add New Order ---
Enter product name: Laptop
Enter quantity: 2
Enter price per unit: 999.99
Order added successfully!
Order ID: 1 | Product: Laptop | Quantity: 2 | Price: $999.99 | Total: $1999.98
```

## Notes
- The application includes input validation for numeric fields
- Order IDs are automatically generated sequentially
- All monetary values are displayed with 2 decimal places
- The program handles edge cases like empty order lists gracefully
