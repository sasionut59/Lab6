package isp.lab6.exercise3;

import java.util.HashMap;
import java.util.Map;

public class ActiveSession {
    private String username;
    private Map<Product, Integer> shoppingCart = new HashMap<>();

    public ActiveSession(String username) {
        this.username = username;
    }

    public void addToCart(Product product, int quantity) {
        shoppingCart.put(product, shoppingCart.getOrDefault(product, 0) + quantity);
    }

    public Map<Product, Integer> getShoppingCart() {
        return shoppingCart;
    }
}