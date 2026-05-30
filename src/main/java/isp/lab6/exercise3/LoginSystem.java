package isp.lab6.exercise3;

import java.util.HashSet;
import java.util.Set;

public class LoginSystem {
    private Set<User> users = new HashSet<>();
    private OnlineStore store;

    public LoginSystem(OnlineStore store) {
        this.store = store;
    }

    public void register(String username, String password) {
        users.add(new User(username, password));
    }

    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {
                store.addSession(username);
                return true;
            }
        }
        return false;
    }

    public boolean logout(String username) {
        store.removeSession(username);
        return true;
    }
}