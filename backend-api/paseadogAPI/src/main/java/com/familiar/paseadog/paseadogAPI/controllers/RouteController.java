package com.familiar.paseadog.paseadogAPI.controllers;

import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.domain.Route;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin
public class RouteController {

    @Autowired
    private IRouteService routeService;

    @PostMapping("/register")
    public MessageResponse registerRoute(@RequestBody Route route) throws ExecutionException, InterruptedException {
        return routeService.registerRoute(route);
    }

    @GetMapping("/id/{id}")
    public Object getRouteById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return routeService.getRouteById(id);
    }

    @GetMapping("/list")
    public List<Route> getListRoutes() throws ExecutionException, InterruptedException {
        return routeService.getListRoutes();
    }
    @DeleteMapping("/id/{id}")
    public Object deleteRouteById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return routeService.deleteRouteById(id);
    }

    @GetMapping("/zones/{zone}")
    public List<Route> getRoutesbyZone(@PathVariable String zone) throws ExecutionException, InterruptedException {
        return routeService.getRoutesbyZone(zone);
    }

}