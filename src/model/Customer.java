package model;

public class Customer extends User {
    private String address;
    private Cart cart;

    public Customer(int id, String name, String email,
                    String password, String address) {

        super(id, name, email, password, "CUSTOMER");

        this.address = address;
        this.cart = new Cart();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Cart getCart() {
        return cart;
    }
}


