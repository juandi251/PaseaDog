package com.familiar.paseadog.paseadogAPI.repository.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Owner;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IOwnerRepository {

    // Definition of common methods
    String create(Owner owner, String id) throws ExecutionException, InterruptedException;
    Owner getById(String id) throws ExecutionException, InterruptedException ;
    List<Owner> getAll() throws ExecutionException, InterruptedException;
    boolean delete(String id) throws ExecutionException, InterruptedException ;

    // Aquí puedes añadir métodos de consulta específicos para Owner si los necesitas
    // Por ejemplo:
    // Owner getByNick(String nick) throws ExecutionException, InterruptedException;
    // List<Owner> getOwnersByState(boolean state) throws ExecutionException, InterruptedException;
}