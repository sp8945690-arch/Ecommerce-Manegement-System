package model;
import java.util.List;
import java.util.ArrayList;
public class Order {

    private int orderId;
    private Customer customer;
    private List<CartItem> items;
    private double totalAmount;
    private double discountAmount;
    private double finalAmount;
    private String paymentMethod;
    private String status;

    public Order(int orderId, Customer customer,
                 List<CartItem> items, double totalAmount,
                 double discountAmount, double finalAmount,
                 String paymentMethod) {

        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();

        for (CartItem item : items) {
            this.items.add(
                new CartItem(item.getProduct(), item.getQuantity()));
        }

        this.totalAmount = totalAmount;
        this.discountAmount = discountAmount;
        this.finalAmount = finalAmount;
        this.paymentMethod = paymentMethod;
        this.status = "CONFIRMED";
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void cancel() {

        if (status.equals("DELIVERED")
                || status.equals("CANCELLED")) {

            throw new IllegalStateException(
                "Order cannot be cancelled.");
        }

        status = "CANCELLED";
    }

    public void ship() {

        if (!status.equals("CONFIRMED")) {
            throw new IllegalStateException(
                "Only confirmed orders can be shipped.");
        }

        status = "SHIPPED";
    }

    public void deliver() {

        if (!status.equals("SHIPPED")) {
            throw new IllegalStateException(
                "Only shipped orders can be delivered.");
        }

        status = "DELIVERED";
    }
}
