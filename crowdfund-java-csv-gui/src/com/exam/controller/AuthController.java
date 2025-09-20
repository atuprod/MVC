package com.exam.controller;

import com.exam.csv.UserRepo;
import com.exam.model.User;

public class AuthController {
    private final UserRepo users;
    public AuthController(UserRepo users){ this.users = users; }

    public User login(String username, String password){
        if (username==null || password==null) return null;
        User u = users.findByUsername(username);
        if (u!=null && password.equals(u.password)) return u;
        return null;
    }
}
