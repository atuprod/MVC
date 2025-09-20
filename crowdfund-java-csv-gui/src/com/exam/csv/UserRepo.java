package com.exam.csv;

import com.exam.model.User;
import java.util.*;

public class UserRepo {
    private final FileDb db;
    private final String file = "users.csv";

    public UserRepo(FileDb db){ this.db = db; }

    public List<User> findAll(){
        List<User> out = new ArrayList<>();
        List<String[]> rows = db.readAll(file);
        for (String[] r : rows){
            if (r.length < 3) continue;
            User u = new User();
            u.id = Integer.parseInt(r[0]);
            u.username = r[1];
            u.password = r[2];
            out.add(u);
        }
        return out;
    }

    public User findByUsername(String username){
        for (User u : findAll()){
            if (u.username.equals(username)) return u;
        }
        return null;
    }
}
