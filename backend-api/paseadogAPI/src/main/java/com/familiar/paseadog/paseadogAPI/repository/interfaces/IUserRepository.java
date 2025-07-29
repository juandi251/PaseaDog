package com.familiar.paseadog.paseadogAPI.repository.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.User;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IUserRepository {

    //Definition of common methods
    String  create(User user, String id) throws ExecutionException, InterruptedException;
    User getById(String id) throws ExecutionException, InterruptedException ;
    List<User> getAll() throws ExecutionException, InterruptedException;
    boolean delete(String id) throws ExecutionException, InterruptedException ;


    //Definition other methods
    User findByEmail(String email) throws ExecutionException, InterruptedException;

}