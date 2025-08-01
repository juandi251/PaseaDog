package com.familiar.paseadog.paseadogAPI.service.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Route;
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IRouteService {
    MessageResponse registerRoute(Route route) throws ExecutionException, InterruptedException;
    Object getRouteById(String id) throws ExecutionException, InterruptedException;
    List<Route> getListRoutes() throws ExecutionException, InterruptedException;
    Object deleteRouteById(String id) throws ExecutionException, InterruptedException;

    List<Route> getRoutesbyZone(String zone) throws ExecutionException, InterruptedException;
}