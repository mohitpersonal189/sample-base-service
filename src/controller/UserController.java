package controller;

import service.UserService;

public class UserController {

    private final UserService service = new UserService();

    public String getUser(String id) {
        return service.getUserById(id);
    }
}
