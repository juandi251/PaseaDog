package com.familiar.paseadog.paseadogAPI.controllers;

import com.familiar.paseadog.paseadogAPI.domain.Owner;
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IOwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/owners")
@CrossOrigin
public class OwnerController {

    @Autowired
    private IOwnerService ownerService;

    @PostMapping("/register")
    public MessageResponse registerOwner(@RequestBody Owner owner) throws ExecutionException, InterruptedException {
        return ownerService.registerOwner(owner);
    }

    @GetMapping("/id/{id}")
    public Object getOwnerById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return ownerService.getOwnerById(id);
    }

    @GetMapping("/list")
    public List<Owner> getListOwners() throws ExecutionException, InterruptedException {
        return ownerService.getListOwners();
    }

    @DeleteMapping("/id/{id}")
    public Object deleteOwnerById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return ownerService.deleteOwnerById(id);
    }
}