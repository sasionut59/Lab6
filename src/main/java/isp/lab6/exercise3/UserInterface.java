package isp.lab6.exercise3;

public class UserInterface {
    private LoginSystem loginSystem;
    private OnlineStore store;

    public UserInterface(LoginSystem loginSystem, OnlineStore store) {
        this.loginSystem = loginSystem;
        this.store = store;
    }

    public void loadInterface() {
        System.out.println("Online store console menu loaded.");
    }
}