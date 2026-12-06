# Ecommerce-Manegement-System
# 🛒 E-Commerce Management System

A console-based E-Commerce application developed using **Core Java**, demonstrating Object-Oriented Programming concepts and real-world shopping operations.

---

## 📌 Table of Contents

1. Project Overview
2. Project Objectives
3. Technologies Used
4. Key Features
5. System Architecture
6. Project Structure
7. Module Description
8. OOP Concepts Implemented
9. Data Storage
10. Application Workflow
11. How to Run the Project
12. Future Enhancements
13. Author

---

## 1. Project Overview

The E-Commerce Management System is a console-based Java application designed to provide basic online shopping functionality.

The system supports two types of users: Customers and Admins.

Customers can register, log in, browse products, search for products, manage shopping carts, place orders and make payments.

Administrators can manage products, update prices, maintain stock and view customer orders.

The project focuses on implementing Core Java concepts and Object-Oriented Programming principles.

## 2. Project Objectives

- Develop a real-world application using Core Java.
- Implement OOP principles.
- Manage customers and administrators.
- Perform product and inventory management.
- Implement shopping cart and order functionality.
- Support multiple payment methods.
- Handle errors using custom exceptions.
- Understand modular application development.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Core Java | Application development |
| OOP | Application design |
| Collections Framework | Data management |
| Exception Handling | Error management |
| Eclipse IDE | Development environment |

## 4. Key Features

### 👤 Customer Management
- Customer registration and login
- View and search products
- Add products to cart
- Remove products from cart
- Update product quantities
- View cart total
- Apply discounts
- Place orders
- View order history

### 🔐 Admin Management
- Admin login
- Add new products
- View and search products
- Update product information
- Manage product stock
- Update product prices
- Remove products
- View customer orders

### 🛍️ Product Management
- Product identification
- Product categorization
- Price management
- Stock management

### 🛒 Cart Management
- Add products to cart
- Remove cart items
- Update quantities
- Calculate total amount

### 📦 Order Management
- Create orders
- Confirm orders
- Cancel orders
- Maintain order status
- View order history

### 💳 Payment Management
- UPI Payment
- Card Payment
- Cash on Delivery

## 5. System Architecture

The application follows a modular architecture.

**Main Components:**

- Model Layer – Represents application entities.
- Service Layer – Handles business logic.
- Payment Layer – Handles payment operations.
- Exception Layer – Handles application-specific errors.
- Main Layer – Controls application execution.

## 6. Project Structure

```text
ECommerceManagementSystem/
│
├── src/
│   │
│   ├── exception/
│   │   ├── InsufficientStockException.java
│   │   └── ProductNotFoundException.java
│   │
│   ├── main/
│   │   └── ECommerceApplication.java
│   │
│   ├── model/
│   │   ├── User.java
│   │   ├── Customer.java
│   │   ├── Admin.java
│   │   ├── Product.java
│   │   ├── Cart.java
│   │   ├── CartItem.java
│   │   └── Order.java
│   │
│   ├── payment/
│   │   ├── Payment.java
│   │   ├── UpiPayment.java
│   │   ├── CardPayment.java
│   │   └── CashPayment.java
│   │
│   └── service/
│       ├── ProductService.java
│       ├── CartService.java
│       ├── OrderService.java
│       ├── CustomerService.java
│       └── PaymentService.java
│
└── README.md
```

## 7. Module Description

| Module | Responsibility |
|---|---|
| User Management | Registration and login |
| Product Management | Product and stock operations |
| Cart Management | Shopping cart operations |
| Order Management | Order creation and tracking |
| Payment Management | Payment processing |
| Discount Management | Applying discounts |

## 8. OOP Concepts Implemented

- **Encapsulation:** Protecting object data through access modifiers.
- **Inheritance:** Reusing common properties and methods.
- **Polymorphism:** Supporting different implementations of common operations.
- **Abstraction:** Hiding implementation details.
- **Interfaces:** Defining common behavior.
- **Constructors:** Initializing objects.

## 9. Data Storage

This version does not use a database.

Data is maintained in Java memory using:

- ArrayList
- HashMap
- HashSet
- Arrays

**Note:** Data is lost when the application terminates because persistent database storage is not implemented.

## 10. Application Workflow

**Customer Workflow:**

Register → Login → View Products → Search Products → Add to Cart → Apply Discount → Checkout → Select Payment → Place Order.

**Admin Workflow:**

Admin Login → Manage Products → Update Stock → View Orders → Logout.

## 11. How to Run the Project

1. Clone this repository.
2. Open Eclipse IDE.
3. Import the project using Existing Projects into Workspace.
4. Navigate to the `main` package.
5. Open `ECommerceApplication.java`.
6. Run the application as a Java Application.
7. Follow the console instructions.

## 12. Future Enhancements

- Integrate MySQL database.
- Develop a web-based user interface.
- Integrate an online payment gateway.
- Implement persistent user authentication.
- Add product image management.
- Develop an order tracking system.

## 13. Author

**Seetaram**

B.Tech – Computer Science and Engineering

Project: E-Commerce Management System

**GitHub Repository:** [View Source Code](https://github.com/sp8945690-arch/Ecommerce-Management-System)

⭐ If you find this project useful, feel free to explore the repository.
