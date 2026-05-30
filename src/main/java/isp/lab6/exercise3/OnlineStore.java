package isp.lab6.exercise3;

import java.util.*;

public class OnlineStore {
    private List<Product> products = new ArrayList<>();
    private Map<String, ActiveSession> sessions = new HashMap<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<Product> getProductsSorted(Comparator<Product> sortCriteria) {
        List<Product> sorted = new ArrayList<>(products);
        sorted.sort(sortCriteria);
        return sorted;
    }

    public void addSession(String username) {
        sessions.put(username, new ActiveSession(username));
    }

    public void removeSession(String username) {
        sessions.remove(username);
    }

    public void addToCart(String username, Product product, int quantity) {
        ActiveSession session = sessions.get(username);
        if (session != null) {
            session.addToCart(product, quantity);
        }
    }

    public String checkout(String username) {
        ActiveSession session = sessions.get(username);
        if (session == null) {
            return "User is not logged in.";
        }

        double total = 0;
        for (Map.Entry<Product, Integer> entry : session.getShoppingCart().entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }

        return "Total price: " + total;
    }
}