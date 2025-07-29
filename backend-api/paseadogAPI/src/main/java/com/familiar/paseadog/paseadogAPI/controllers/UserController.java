package com.familiar.paseadog.paseadogAPI.controllers;


import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.domain.User;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private IUserService userService;

    @PostMapping("/register")
    public MessageResponse registerUser(@RequestBody User user) throws ExecutionException, InterruptedException {
        return userService.registerUser(user);
    }
    @GetMapping("/user/{id}")
    public Object getUserById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return userService.getUserById(id);
    }

    @GetMapping("/list")
    public List<User> getListUsers() throws ExecutionException, InterruptedException {
        return userService.getListUsers();
    }
    @DeleteMapping("/user/{id}")
    public Object deleteUserbyId(@PathVariable String id) throws ExecutionException, InterruptedException {
        return userService.deleteUserbyId(id);
    }

    @GetMapping("/email/{email}")
    public Object getUserbyEmail(@PathVariable String email) throws ExecutionException, InterruptedException {
        return userService.getUserbyEmail(email);
    }


}
