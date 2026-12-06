package model;
import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void addItem(Product product, int quantity) {

        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException(
                "Invalid product or quantity.");
        }

        for (CartItem item : items) {

            if (item.getProduct().getProductId()
                    == product.getProductId()) {

                item.setQuantity(
                    item.getQuantity() + quantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
    }

    public void removeItem(int productId) {

        boolean removed = items.removeIf(
            item -> item.getProduct().getProductId()
                    == productId);

        if (!removed) {
            throw new IllegalArgumentException(
                "Product not found in cart.");
        }
    }

    public void updateQuantity(int productId, int quantity) {

        for (CartItem item : items) {

            if (item.getProduct().getProductId()
                    == productId) {

                item.setQuantity(quantity);
                return;
            }
        }

        throw new IllegalArgumentException(
            "Product not found in cart.");
    }

    public double getCartTotal() {

        double total = 0;

        for (CartItem item : items) {
            total += item.getItemTotal();
        }

        return total;
    }

    public void clearCart() {
        items.clear();
    }
}

