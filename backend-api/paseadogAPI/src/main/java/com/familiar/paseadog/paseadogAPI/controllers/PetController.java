package com.familiar.paseadog.paseadogAPI.controllers;

import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.domain.Pet;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IPetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin
public class PetController {

    @Autowired
    private IPetService petService;

    @PostMapping("/register")
    public MessageResponse registerPet(@RequestBody Pet pet) throws ExecutionException, InterruptedException {
        return petService.registerPet(pet);
    }

    @GetMapping("/user/{id}")
    public Object getPetById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return petService.getPetById(id);
    }

    @GetMapping("/list")
    public List<Pet> getListPets() throws ExecutionException, InterruptedException {
        return petService.getListPets();
    }
    @DeleteMapping("/user/{id}")
    public Object deletePetbyId(@PathVariable String id) throws ExecutionException, InterruptedException {
        return petService.deletePetbyId(id);
    }

    @GetMapping("/breeds/{breed}")
    public List<Pet> getPetsbyBreed(@PathVariable String breed) throws ExecutionException, InterruptedException {
        return petService.getPetsbyBreed(breed);
    }

}
