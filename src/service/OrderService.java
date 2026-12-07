package service;

import model.Cart;
import model.CartItem;
import model.Customer;
import model.Order;

import exception.InsufficientStockException;

import java.util.ArrayList;
import java.util.List;
public class OrderService {
    private List<Order> orders = new ArrayList<>();

    private int nextOrderId = 1001;

    public Order checkout(Customer customer,
                          PaymentService paymentService,
                          int paymentChoice,
                          double discountPercentage,
                          java.util.Scanner scanner)
            throws InsufficientStockException {

        Cart cart = customer.getCart();

        if (cart.isEmpty()) {
            throw new IllegalStateException("Cart is empty.");
        }

        // Step 1: Validate stock before payment

        for (CartItem item : cart.getItems()) {

            if (item.getQuantity()
                    > item.getProduct().getStock()) {

                throw new InsufficientStockException(
                    "Insufficient stock for "
                    + item.getProduct().getName());
            }
        }

        // Step 2: Calculate total

        double total = cart.getCartTotal();

        // Step 3: Calculate discount

        Discount discount =
            new PercentageDiscount(discountPercentage);

        double discountAmount =
            discount.calculateDiscount(total);

        double finalAmount = total - discountAmount;

        System.out.println("\n===== ORDER BILL =====");
        System.out.println("Total Amount: Rs." + total);
        System.out.println("Discount: Rs." + discountAmount);
        System.out.println("Final Amount: Rs." + finalAmount);

        // Step 4: Process payment

        boolean paid = paymentService.processPayment(
            paymentChoice, finalAmount, scanner);

        if (!paid) {
            throw new IllegalStateException("Payment failed.");
        }

        // Step 5: Reduce stock

        for (CartItem item : cart.getItems()) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        // Step 6: Create order

        Order order = new Order(
            nextOrderId++,
            customer,
            cart.getItems(),
            total,
            discountAmount,
            finalAmount,
            paymentService.getPaymentMethod(paymentChoice)
        );

        orders.add(order);

        // Step 7: Clear cart

        cart.clearCart();

        System.out.println("\nOrder placed successfully!");
        System.out.println("Order ID: " + order.getOrderId());

        return order;
    }

    public List<Order> getOrdersByCustomer(Customer customer) {

        List<Order> customerOrders = new ArrayList<>();

        for (Order order : orders) {

            if (order.getCustomer().getId() == customer.getId()) {
                customerOrders.add(order);
            }
        }

        return customerOrders;
    }

    public List<Order> getAllOrders() {

        return new ArrayList<>(orders);
    }

    public void cancelOrder(int orderId) {

        for (Order order : orders) {

            if (order.getOrderId() == orderId) {

                order.cancel();

                System.out.println("Order cancelled successfully!");
                return;
            }
        }

        throw new IllegalArgumentException("Order not found.");
    }
}
