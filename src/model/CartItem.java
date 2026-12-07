package model;

public class CartItem {

    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {

        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException(
                "Invalid cart item.");
        }

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero.");
        }

        this.quantity = quantity;
    }

    public double getItemTotal() {
        return product.getPrice() * quantity;
    }
}
