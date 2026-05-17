package com.example.cropdisease.Controller;

import com.example.cropdisease.entity.User;
import com.example.cropdisease.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    UserRepository repo;

    // GET ALL USERS
    @GetMapping("/users")
    public List<User> getUsers() {

        return repo.findAll();
    }

    // REGISTER USER
    @PostMapping("/users")
    public User addUser(@RequestBody User user) {

        return repo.save(user);
    }

    // LOGIN USER
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser =
                repo.findByEmail(user.getEmail());

        if(existingUser != null &&
           existingUser.getPassword()
                   .equals(user.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Email or Password";
    }
}