package service;
import model.Customer;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class CustomerService {

    private List<Customer> customers = new ArrayList<>();

    private Set<String> emails = new HashSet<>();

    private int nextCustomerId = 1;

    public Customer register(String name, String email,
                             String password, String address) {

        if (name.isBlank() || email.isBlank()
                || password.isBlank() || address.isBlank()) {

            throw new IllegalArgumentException(
                "All fields are required.");
        }

        if (emails.contains(email.toLowerCase())) {
            throw new IllegalArgumentException(
                "Email already registered.");
        }

        Customer customer = new Customer(
            nextCustomerId++, name, email, password, address);

        customers.add(customer);
        emails.add(email.toLowerCase());

        System.out.println("Registration successful!");

        return customer;
    }

    public Customer login(String email, String password) {

        for (Customer customer : customers) {

            if (customer.getEmail().equalsIgnoreCase(email)
                    && customer.getPassword().equals(password)) {

                System.out.println("Login successful!");
                return customer;
            }
        }

        throw new IllegalArgumentException(
            "Invalid email or password.");
    }

    public List<Customer> getAllCustomers() {

        return new ArrayList<>(customers);
    }
}
