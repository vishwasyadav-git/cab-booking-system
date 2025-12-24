package com.cabbookingapplication.controllers;

import com.cabbookingapplication.DTOs.UserRequest;
import com.cabbookingapplication.models.User;
import com.cabbookingapplication.services.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public String addUser(@RequestBody @Valid UserRequest req) {
        userService.addUser(new User(req.name(), req.gender(), req.age()));
        return "User added successfully";
    }
}
