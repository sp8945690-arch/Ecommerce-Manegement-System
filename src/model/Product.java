package model;
import exception.InsufficientStockException;
public abstract class Product {

    private int productId;
    private String name;
    private double price;
    private int stock;
    private String category;

    public Product(int productId, String name,
                   double price, int stock, String category) {

        this.productId = productId;
        this.name = name;
        setPrice(price);
        setStock(stock);
        this.category = category;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException(
                "Price cannot be negative.");
        }
        this.price = price;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException(
                "Stock cannot be negative.");
        }
        this.stock = stock;
    }

    public void reduceStock(int quantity)
            throws InsufficientStockException {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be positive.");
        }

        if (quantity > stock) {
            throw new InsufficientStockException(
                "Insufficient stock for " + name);
        }

        stock -= quantity;
    }

    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Invalid quantity.");
        }

        stock += quantity;
    }

    @Override
    public String toString() {
        return "ID: " + productId
                + " | Name: " + name
                + " | Price: Rs." + price
                + " | Stock: " + stock
                + " | Category: " + category;
    }
}
