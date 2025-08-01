package com.familiar.paseadog.paseadogAPI.repository.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Route;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IRouteRepository {

    // Definition of common methods
    String create(Route route, String id) throws ExecutionException, InterruptedException;
    Route getById(String id) throws ExecutionException, InterruptedException ;
    List<Route> getAll() throws ExecutionException, InterruptedException;
    boolean delete(String id) throws ExecutionException, InterruptedException ;

    // Definition other methods
    List<Route> getRoutesbyZone(String zone) throws ExecutionException, InterruptedException;

}