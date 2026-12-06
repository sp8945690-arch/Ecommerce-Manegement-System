package service;
import exception.ProductNotFoundException;
import model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class ProductService {

    private Map<Integer, Product> products = new HashMap<>();

    public void addProduct(Product product) {

        if (products.containsKey(product.getProductId())) {
            throw new IllegalArgumentException(
                "Product ID already exists.");
        }

        products.put(product.getProductId(), product);

        System.out.println("Product added successfully!");
    }

    public List<Product> getAllProducts() {

        return new ArrayList<>(products.values());
    }

    public Product getProductById(int productId)
            throws ProductNotFoundException {

        Product product = products.get(productId);

        if (product == null) {
            throw new ProductNotFoundException(
                "Product not found with ID: " + productId);
        }

        return product;
    }

    public List<Product> searchByName(String keyword) {

        List<Product> result = new ArrayList<>();

        for (Product product : products.values()) {

            if (product.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                result.add(product);
            }
        }

        return result;
    }

    public void updateProduct(int id, String name, double price)
            throws ProductNotFoundException {

        Product product = getProductById(id);

        product.setName(name);
        product.setPrice(price);

        System.out.println("Product updated successfully!");
    }

    public void updateStock(int id, int stock)
            throws ProductNotFoundException {

        Product product = getProductById(id);

        product.setStock(stock);

        System.out.println("Stock updated successfully!");
    }

    public void removeProduct(int id)
            throws ProductNotFoundException {

        getProductById(id);

        products.remove(id);

        System.out.println("Product removed successfully!");
    }
}
