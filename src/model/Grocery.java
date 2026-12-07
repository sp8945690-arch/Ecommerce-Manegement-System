package model;

public class Grocery extends Product {
    private String expiryDate;

    public Grocery(int id, String name, double price,
                   int stock, String expiryDate) {

        super(id, name, price, stock, "Grocery");
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }
}
