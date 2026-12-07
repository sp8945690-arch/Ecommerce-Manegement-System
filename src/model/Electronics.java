package model;

public class Electronics extends Product {

    private int warrantyMonths;

    public Electronics(int id, String name, double price,
                       int stock, int warrantyMonths) {

        super(id, name, price, stock, "Electronics");
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }
}

