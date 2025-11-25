package model;

import java.util.ArrayList;

public class Cart {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) { products.add(p); }
    public void removeProduct(Product p) { products.remove(p); }
    public ArrayList<Product> getProducts() { return products; }

    public double getTotal() {
        double total = 0;
        for (Product p : products) total += p.getPrice();
        return total;
    }
}