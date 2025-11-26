package service;

import model.User;

public class UserService {

    public String getUserById(String id) {

        System.out.println("Fetching user: " + id); // Logging added

        return new User(id, "John Doe").toString();
    }

    public boolean isAdmin(String id) {
        return id.equals("admin"); // BUG: Hardcoded role check
    }

}
