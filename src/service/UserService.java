package service;

import model.User;

public class UserService {

    public String getUserById(String id) {
        return new User(id, "John Doe").toString();
    }
}
