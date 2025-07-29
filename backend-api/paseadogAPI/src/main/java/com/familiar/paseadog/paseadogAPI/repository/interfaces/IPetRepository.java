package com.familiar.paseadog.paseadogAPI.repository.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Pet;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IPetRepository {

    //Definition of common methods
    String  create(Pet pet, String id) throws ExecutionException, InterruptedException;
    Pet getById(String id) throws ExecutionException, InterruptedException ;
    List<Pet> getAll() throws ExecutionException, InterruptedException;
    boolean delete(String id) throws ExecutionException, InterruptedException ;

    //Definition other methods
    List<Pet> getPetsbyBreed(String breed) throws ExecutionException, InterruptedException;

}
