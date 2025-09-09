package com.familiar.paseadog.paseadogAPI.service.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Owner;
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IOwnerService {
    // Definition of common methods
    MessageResponse registerOwner(Owner owner) throws ExecutionException, InterruptedException;
    Object getOwnerById(String id) throws ExecutionException, InterruptedException;
    List<Owner> getListOwners() throws ExecutionException, InterruptedException;
    Object deleteOwnerById(String id) throws ExecutionException, InterruptedException;


}