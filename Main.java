import java.util.ArrayList;
import java.util.Scanner;

class Order {
    private int id;
    private String productName;
    private int quantity;
    private double price;

    public Order(int id, String productName, int quantity, double price) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotalValue() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return String.format("Order ID: %d | Product: %s | Quantity: %d | Price: $%.2f | Total: $%.2f",
                id, productName, quantity, price, getTotalValue());
    }
}

public class Main {
    private static ArrayList<Order> orders = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextOrderId = 1;

    public static void main(String[] args) {
        System.out.println("=== Order Management System ===");
        
        while (true) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    addOrder();
                    break;
                case 2:
                    viewAllOrders();
                    break;
                case 3:
                    calculateTotalOrderValue();
                    break;
                case 4:
                    searchOrderById();
                    break;
                case 5:
                    deleteOrder();
                    break;
                case 6:
                    updateOrder();
                    break;
                case 7:
                    System.out.println("Thank you for using Order Management System. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add a new order");
        System.out.println("2. View all orders");
        System.out.println("3. Calculate total order value");
        System.out.println("4. Search order by ID");
        System.out.println("5. Delete order");
        System.out.println("6. Update order");
        System.out.println("7. Exit");
        System.out.print("Enter your choice (1-7): ");
    }

    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static void addOrder() {
        System.out.println("\n--- Add New Order ---");
        
        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();
        
        int quantity = getValidIntInput("Enter quantity: ");
        double price = getValidDoubleInput("Enter price per unit: ");
        
        Order order = new Order(nextOrderId++, productName, quantity, price);
        orders.add(order);
        
        System.out.println("Order added successfully!");
        System.out.println(order);
    }

    private static void viewAllOrders() {
        System.out.println("\n--- All Orders ---");
        
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    private static void calculateTotalOrderValue() {
        System.out.println("\n--- Total Order Value ---");
        
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        
        double totalValue = 0;
        for (Order order : orders) {
            totalValue += order.getTotalValue();
        }
        
        System.out.printf("Total value of all orders: $%.2f\n", totalValue);
    }

    private static void searchOrderById() {
        System.out.println("\n--- Search Order by ID ---");
        
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        
        int orderId = getValidIntInput("Enter order ID to search: ");
        
        for (Order order : orders) {
            if (order.getId() == orderId) {
                System.out.println("Order found:");
                System.out.println(order);
                return;
            }
        }
        
        System.out.println("Order with ID " + orderId + " not found.");
    }

    private static void deleteOrder() {
        System.out.println("\n--- Delete Order ---");
        
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        
        int orderId = getValidIntInput("Enter order ID to delete: ");
        
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId() == orderId) {
                Order deletedOrder = orders.remove(i);
                System.out.println("Order deleted successfully:");
                System.out.println(deletedOrder);
                return;
            }
        }
        
        System.out.println("Order with ID " + orderId + " not found.");
    }

    private static void updateOrder() {
        System.out.println("\n--- Update Order ---");
        
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        
        int orderId = getValidIntInput("Enter order ID to update: ");
        
        for (Order order : orders) {
            if (order.getId() == orderId) {
                System.out.println("Current order details:");
                System.out.println(order);
                
                System.out.println("\nEnter new details (press Enter to keep current value):");
                
                System.out.print("Product name [" + order.getProductName() + "]: ");
                String productName = scanner.nextLine();
                if (!productName.trim().isEmpty()) {
                    order.setProductName(productName);
                }
                
                System.out.print("Quantity [" + order.getQuantity() + "]: ");
                String quantityInput = scanner.nextLine();
                if (!quantityInput.trim().isEmpty()) {
                    try {
                        int quantity = Integer.parseInt(quantityInput);
                        if (quantity > 0) {
                            order.setQuantity(quantity);
                        } else {
                            System.out.println("Invalid quantity. Keeping current value.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid quantity. Keeping current value.");
                    }
                }
                
                System.out.print("Price [" + order.getPrice() + "]: ");
                String priceInput = scanner.nextLine();
                if (!priceInput.trim().isEmpty()) {
                    try {
                        double price = Double.parseDouble(priceInput);
                        if (price >= 0) {
                            order.setPrice(price);
                        } else {
                            System.out.println("Invalid price. Keeping current value.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid price. Keeping current value.");
                    }
                }
                
                System.out.println("Order updated successfully:");
                System.out.println(order);
                return;
            }
        }
        
        System.out.println("Order with ID " + orderId + " not found.");
    }

    private static int getValidIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static double getValidDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
