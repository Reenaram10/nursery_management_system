package com.nursery.management.controller;

import com.nursery.management.model.AppUser;
import com.nursery.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser user) {
        if (user.getRole() == null) {
            user.setRole("CUSTOMER"); // Default role
        }
        return userService.registerUser(user);
    }
}
