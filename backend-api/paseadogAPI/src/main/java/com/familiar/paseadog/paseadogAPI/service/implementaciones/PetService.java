package com.familiar.paseadog.paseadogAPI.service.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Pet;
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IPetRepository;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IPetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

@Service
public class PetService implements IPetService {
    @Autowired
    private IPetRepository petRepository;


    @Override
    public MessageResponse registerPet(Pet pet) throws ExecutionException, InterruptedException {
        if (pet.getName() == null || pet.getName() .isBlank())
        {
            return new MessageResponse("400","El campo nombre es Obligatorio",null,null);
        }else {
            return  new MessageResponse("200","Mascota creada exitosamente",petRepository.create(pet, null),pet);
        }
    }

    @Override
    public Object getPetById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank())
        {
            return new MessageResponse("400","Id es obligatorio",null,null);
        }else {
            Pet pet = petRepository.getById(id);
            return Objects.requireNonNullElseGet(pet, () -> new MessageResponse("404", "Mascota no encontrado", null, null));

        }
    }

    @Override
    public List<Pet> getListPets() throws ExecutionException, InterruptedException {
        return petRepository.getAll();
    }

    @Override
    public Object deletePetbyId(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank())
        {
            return new MessageResponse("400","Id es obligatorio",null,null);
        }else {
            if(petRepository.delete(id)) {
                return new MessageResponse("200", "Mascota borrada exitosamente", id, null);
            }else{
                return new MessageResponse("404", "Mascota no encontrada", id, null);
            }
        }
    }

    @Override
    public List<Pet> getPetsbyBreed(String breed) throws ExecutionException, InterruptedException {
        //implementar que la raza recibida sea una raza valida de mi listado de razas
        return petRepository.getPetsbyBreed(breed);
    }



}
