package com.familiar.paseadog.paseadogAPI.service.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.domain.User;

import java.util.concurrent.ExecutionException;
import java.util.List;


public interface IUserService {
    //Definition of common methods
    MessageResponse registerUser(User user) throws ExecutionException, InterruptedException;
    Object getUserById(String id) throws ExecutionException, InterruptedException;
    List<User> getListUsers() throws ExecutionException, InterruptedException;
    Object deleteUserbyId(String id) throws ExecutionException, InterruptedException;

    //Definition other methods
    Object getUserbyEmail(String email) throws ExecutionException, InterruptedException;


}