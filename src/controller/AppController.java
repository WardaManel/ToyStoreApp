package controller;

import model.Cart;
import model.Product;
import model.Review;

import java.util.ArrayList;

public class AppController {
    private static AppController instance; 
    private Cart cart = new Cart();
    private ArrayList<Product> products = new ArrayList<>();

    private AppController() {
        products.add(new Product("Peppa Pig Microphone", 500, "Babies", "src/pictures/babies1.png"));
        products.add(new Product("Baby Shark Toy", 800, "Babies", "src/pictures/babies2.png"));
        products.add(new Product("Paw Patrol Plush", 1200, "Babies", "src/pictures/babies3.png"));
        products.add(new Product("VTech Ride-On Deer", 1400, "Babies", "src/pictures/babies4.png"));
        products.add(new Product("Baby Play Gym", 1500, "Babies", "src/pictures/babies5.png"));
        products.add(new Product("Puppy Walker", 1800, "Babies", "src/pictures/babies6.png"));

        products.add(new Product("Cash Register", 1300, "Girls", "src/pictures/girls1.png"));
        products.add(new Product("Baby Walker", 1500, "Girls", "src/pictures/girls2.png"));
        products.add(new Product("Kitty Car", 2000, "Girls", "src/pictures/girls3.png"));
        products.add(new Product("Kids Camera", 2500, "Girls", "src/pictures/girls4.png"));
        products.add(new Product("Stamp Set", 1200, "Girls", "src/pictures/girls5.png"));
        products.add(new Product("Play Gym", 900, "Girls", "src/pictures/girls6.png"));

        products.add(new Product("Cars Radios", 800, "Boys", "src/pictures/boys1.png"));
        products.add(new Product("Cars Pad", 1300, "Boys", "src/pictures/boys2.png"));
        products.add(new Product("Quad Bike", 1700, "Boys", "src/pictures/boys3.png"));
        products.add(new Product("Camo Radios", 1000, "Boys", "src/pictures/boys4.png"));
        products.add(new Product("Shadow RC", 2500, "Boys", "src/pictures/boys5.png"));
        products.add(new Product("Web Shooter", 5000, "Boys", "src/pictures/boys6.png"));
    }
private ArrayList<Review> reviews = new ArrayList<>();

public ArrayList<Review> getReviews() {
    return reviews;
}

public void addReview(Review r) {
    reviews.add(r);
}


    
    public static AppController getInstance() {
        if (instance == null) instance = new AppController();
        return instance;
    }

    public Cart getCart() { return cart; }
    public ArrayList<Product> getProducts() { return products; }

public ArrayList<Product> searchProducts(String keyword) {
    ArrayList<Product> result = new ArrayList<>();
    keyword = keyword.toLowerCase();

    for (Product p : products) {
        if (p.getName().toLowerCase().contains(keyword)) {
            result.add(p);
        }
    }
    return result;
}
}