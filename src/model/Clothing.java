package model;

public class Clothing extends Product{

    private String size;

    public Clothing(int id, String name, double price,
                    int stock, String size) {

        super(id, name, price, stock, "Clothing");
        this.size = size;
    }

    public String getSize() {
        return size;
    }
}


