package main;
import java.util.Scanner;

import model.*;
import service.*;
import exception.*;
public class EcommerceApplication {

    private static Scanner scanner = new Scanner(System.in);

    private static ProductService productService =
            new ProductService();

    private static CustomerService customerService =
            new CustomerService();

    private static CartService cartService =
            new CartService();

    private static OrderService orderService =
    		
            new OrderService();

    private static PaymentService paymentService =
            new PaymentService();

    // Admin login details for this project
    private static final String ADMIN_EMAIL = "admin@gmail.com";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {

        loadSampleProducts();

        while (true) {

            System.out.println("\n================================");
            System.out.println("   E-COMMERCE MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Customer Registration");
            System.out.println("2. Customer Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    registerCustomer();
                    break;

                case 2:
                    customerLogin();
                    break;

                case 3:
                    adminLogin();
                    break;

                case 4:
                    System.out.println("Thank you for visiting!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Customer Registration

    private static void registerCustomer() {

        try {

            System.out.println("\n===== CUSTOMER REGISTRATION =====");

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            System.out.print("Enter address: ");
            String address = scanner.nextLine();

            customerService.register(
                name, email, password, address);

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Customer Login

    private static void customerLogin() {

        try {

            System.out.println("\n===== CUSTOMER LOGIN =====");

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            Customer customer =
                    customerService.login(email, password);

            customerMenu(customer);

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Customer Menu

    private static void customerMenu(Customer customer) {

        while (true) {

            System.out.println("\n===== CUSTOMER MENU =====");

            System.out.println("Welcome, " + customer.getName());

            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Remove Product from Cart");
            System.out.println("6. Update Cart Quantity");
            System.out.println("7. Checkout");
            System.out.println("8. View My Orders");
            System.out.println("9. Logout");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    displayProducts();
                    break;

                case 2:
                    searchProduct();
                    break;

                case 3:
                    addToCart(customer);
                    break;

                case 4:
                    cartService.viewCart(customer.getCart());
                    break;

                case 5:
                    removeFromCart(customer);
                    break;

                case 6:
                    updateCart(customer);
                    break;

                case 7:
                    checkout(customer);
                    break;

                case 8:
                    viewMyOrders(customer);
                    break;

                case 9:
                    System.out.println("Logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Display Products

    private static void displayProducts() {

        System.out.println("\n===== AVAILABLE PRODUCTS =====");

        if (productService.getAllProducts().isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : productService.getAllProducts()) {

            System.out.println(product);

        }
    }

    // Search Product

    private static void searchProduct() {

        System.out.print("Enter product name: ");
        String keyword = scanner.nextLine();

        var result = productService.searchByName(keyword);

        if (result.isEmpty()) {

            System.out.println("No matching products found.");

        } else {

            System.out.println("\n===== SEARCH RESULTS =====");

            for (Product product : result) {
                System.out.println(product);
            }
        }
    }

    // Add Product to Cart

    private static void addToCart(Customer customer) {

        try {

            int id = readInt("Enter product ID: ");

            Product product = productService.getProductById(id);

            int quantity = readInt("Enter quantity: ");

            cartService.addToCart(
                customer.getCart(), product, quantity);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Remove Product from Cart

    private static void removeFromCart(Customer customer) {

        try {

            int id = readInt("Enter product ID to remove: ");

            cartService.removeFromCart(customer.getCart(), id);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update Cart Quantity

    private static void updateCart(Customer customer) {

        try {

            int id = readInt("Enter product ID: ");

            Product product = productService.getProductById(id);

            int quantity = readInt("Enter new quantity: ");

            cartService.updateQuantity(
                customer.getCart(), product, quantity);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Checkout

    private static void checkout(Customer customer) {

        try {

            System.out.println("\n===== PAYMENT OPTIONS =====");

            System.out.println("1. UPI Payment");
            System.out.println("2. Card Payment");
            System.out.println("3. Cash on Delivery");

            int paymentChoice =
                    readInt("Select payment method: ");

            System.out.println("\n===== DISCOUNT =====");

            System.out.println("1. Apply 10% Discount");
            System.out.println("2. No Discount");

            int discountChoice =
                    readInt("Select discount: ");

            double discountPercentage;

            if (discountChoice == 1) {
                discountPercentage = 10;
            } else if (discountChoice == 2) {
                discountPercentage = 0;
            } else {
                System.out.println("Invalid discount choice.");
                return;
            }

            orderService.checkout(
                customer,
                paymentService,
                paymentChoice,
                discountPercentage,
                scanner
            );

        } catch (Exception e) {

            System.out.println("Checkout failed: " + e.getMessage());
        }
    }

    // Customer Order History

    private static void viewMyOrders(Customer customer) {

        var orders = orderService.getOrdersByCustomer(customer);

        if (orders.isEmpty()) {

            System.out.println("No orders found.");

            return;
        }

        System.out.println("\n===== MY ORDERS =====");

        for (Order order : orders) {

            System.out.println(
                "Order ID: " + order.getOrderId());

            System.out.println(
                "Total: Rs." + order.getTotalAmount());

            System.out.println(
                "Discount: Rs." + order.getDiscountAmount());

            System.out.println(
                "Final Amount: Rs." + order.getFinalAmount());

            System.out.println(
                "Payment: " + order.getPaymentMethod());

            System.out.println(
                "Status: " + order.getStatus());

            System.out.println("-------------------------");
        }
    }

    // Admin Login

    private static void adminLogin() {

        System.out.println("\n===== ADMIN LOGIN =====");

        System.out.print("Enter admin email: ");
        String email = scanner.nextLine();

        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();

        if (email.equals(ADMIN_EMAIL)
                && password.equals(ADMIN_PASSWORD)) {

            System.out.println("Admin login successful!");

            adminMenu();

        } else {

            System.out.println("Invalid admin credentials.");
        }
    }

    // Admin Menu

    private static void adminMenu() {

        while (true) {

            System.out.println("\n===== ADMIN MENU =====");

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Remove Product");
            System.out.println("6. View All Orders");
            System.out.println("7. Logout");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    updateStock();
                    break;

                case 5:
                    removeProduct();
                    break;

                case 6:
                    viewAllOrders();
                    break;

                case 7:
                    System.out.println("Admin logged out.");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add Product

    private static void addProduct() {

        try {

            System.out.println("\n===== ADD PRODUCT =====");

            System.out.println("1. Electronics");
            System.out.println("2. Clothing");
            System.out.println("3. Grocery");

            int category = readInt("Select category: ");

            int id = readInt("Enter product ID: ");

            System.out.print("Enter product name: ");
            String name = scanner.nextLine();

            double price = readDouble("Enter price: ");

            int stock = readInt("Enter stock: ");

            Product product;

            switch (category) {

                case 1:

                    int warranty =
                        readInt("Enter warranty months: ");

                    product = new Electronics(
                        id, name, price, stock, warranty);

                    break;

                case 2:

                    System.out.print("Enter clothing size: ");
                    String size = scanner.nextLine();

                    product = new Clothing(
                        id, name, price, stock, size);

                    break;

                case 3:

                    System.out.print("Enter expiry date: ");
                    String expiry = scanner.nextLine();

                    product = new Grocery(
                        id, name, price, stock, expiry);

                    break;

                default:

                    System.out.println("Invalid category.");
                    return;
            }

            productService.addProduct(product);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update Product

    private static void updateProduct() {

        try {

            int id = readInt("Enter product ID: ");

            System.out.print("Enter new product name: ");
            String name = scanner.nextLine();

            double price = readDouble("Enter new price: ");

            productService.updateProduct(id, name, price);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update Stock

    private static void updateStock() {

        try {

            int id = readInt("Enter product ID: ");

            int stock = readInt("Enter new stock: ");

            productService.updateStock(id, stock);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Remove Product

    private static void removeProduct() {

        try {

            int id = readInt("Enter product ID: ");

            productService.removeProduct(id);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // View All Orders

    private static void viewAllOrders() {

        var orders = orderService.getAllOrders();

        if (orders.isEmpty()) {

            System.out.println("No orders available.");

            return;
        }

        System.out.println("\n===== ALL ORDERS =====");

        for (Order order : orders) {

            System.out.println(
                "Order ID: " + order.getOrderId());

            System.out.println(
                "Customer: " + order.getCustomer().getName());

            System.out.println(
                "Amount: Rs." + order.getFinalAmount());

            System.out.println(
                "Status: " + order.getStatus());

            System.out.println("----------------------");
        }
    }

    // Load Sample Products

    private static void loadSampleProducts() {

        productService.addProduct(
            new Electronics(101, "Laptop", 55000, 10, 24));

        productService.addProduct(
            new Electronics(102, "Mobile", 20000, 15, 12));

        productService.addProduct(
            new Clothing(103, "T-Shirt", 500, 30, "M"));

        productService.addProduct(
            new Clothing(104, "Jeans", 1200, 20, "L"));

        productService.addProduct(
            new Grocery(105, "Rice", 60, 100, "2027-12-31"));

        productService.addProduct(
            new Grocery(106, "Sugar", 45, 80, "2027-10-31"));

        System.out.println("Sample products loaded successfully!");
    }

    // Read Integer Safely

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read Double Safely

    private static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
