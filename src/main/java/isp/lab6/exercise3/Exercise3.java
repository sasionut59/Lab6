package isp.lab6.exercise3;

public class Exercise3 {
    public static void main(String[] args) {
        OnlineStore store = new OnlineStore();

        Product laptop = new Product("Laptop", 3500);
        Product phone = new Product("Phone", 2000);

        store.addProduct(laptop);
        store.addProduct(phone);

        LoginSystem loginSystem = new LoginSystem(store);

        loginSystem.register("ionut", "1234");

        if (loginSystem.login("ionut", "1234")) {
            store.addToCart("ionut", laptop, 1);
            store.addToCart("ionut", phone, 2);

            System.out.println(store.checkout("ionut"));
        }

        loginSystem.logout("ionut");
    }
}