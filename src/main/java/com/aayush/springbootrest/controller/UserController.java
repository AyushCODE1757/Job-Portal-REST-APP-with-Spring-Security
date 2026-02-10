package com.aayush.springbootrest.controller;


import com.aayush.springbootrest.model.User;
import com.aayush.springbootrest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("http://localhost:3000")
public class UserController {
    @Autowired
    UserService service;
    @PostMapping("register")
    public User register(@RequestBody User user){
        return service.saveUser(user);
    }
}
