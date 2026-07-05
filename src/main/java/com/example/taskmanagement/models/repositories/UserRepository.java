package com.example.taskmanagement.models.repositories;

import com.example.taskmanagement.models.entities.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    List<User> users =  new ArrayList<>();

    public UserRepository() {
        users.add(new User(1, "user1", "user1@gmail.com", "ADMIN"));
        users.add(new User(2, "user2", "user2@gmail.com", "USER"));
        users.add(new User(3, "user3", "user3@gmail.com", "USER"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
