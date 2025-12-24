package com.cabbookingapplication.services;

import com.cabbookingapplication.exceptions.UserNotFoundException;
import com.cabbookingapplication.models.User;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final Map<String, User> users = new ConcurrentHashMap<>();

    public void addUser(User user) {
        users.put(user.getName(), user);
    }

    public User getUser(String name) throws UserNotFoundException {
        User user = users.get(name);
        if (user == null) {
            throw new UserNotFoundException("User not found: " + name);
        }
        return user;
    }
}
