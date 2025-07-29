package com.familiar.paseadog.paseadogAPI.service.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Pet;
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IPetService {
    //Definition of common methods
    MessageResponse registerPet(Pet pet) throws ExecutionException, InterruptedException;
    Object getPetById(String id) throws ExecutionException, InterruptedException;
    List<Pet> getListPets() throws ExecutionException, InterruptedException;
    Object deletePetbyId(String id) throws ExecutionException, InterruptedException;

    //Definition other methods

    List<Pet> getPetsbyBreed(String raza) throws ExecutionException, InterruptedException;

}
