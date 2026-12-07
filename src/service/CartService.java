package service;
import model.Cart;
import model.CartItem;
import model.Product;

import exception.InsufficientStockException;
public class CartService {
    public void addToCart(Cart cart, Product product, int quantity)
            throws InsufficientStockException {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero.");
        }

        int existingQuantity = 0;

        for (CartItem item : cart.getItems()) {

            if (item.getProduct().getProductId()
                    == product.getProductId()) {

                existingQuantity = item.getQuantity();
                break;
            }
        }

        if (existingQuantity + quantity > product.getStock()) {
            throw new InsufficientStockException(
                "Only " + product.getStock()
                + " items are available.");
        }

        cart.addItem(product, quantity);

        System.out.println("Product added to cart!");
    }

    public void removeFromCart(Cart cart, int productId) {

        cart.removeItem(productId);

        System.out.println("Product removed from cart!");
    }

    public void updateQuantity(Cart cart, Product product,
                               int quantity)
            throws InsufficientStockException {

        if (quantity > product.getStock()) {
            throw new InsufficientStockException(
                "Insufficient stock available.");
        }

        cart.updateQuantity(product.getProductId(), quantity);

        System.out.println("Quantity updated!");
    }

    public void viewCart(Cart cart) {

        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n===== YOUR CART =====");

        for (CartItem item : cart.getItems()) {

            System.out.println(
                "Product: " + item.getProduct().getName()
                + " | Quantity: " + item.getQuantity()
                + " | Total: Rs." + item.getItemTotal());
        }

        System.out.println("--------------------------");
        System.out.println(
            "Cart Total: Rs." + cart.getCartTotal());
    }
}


