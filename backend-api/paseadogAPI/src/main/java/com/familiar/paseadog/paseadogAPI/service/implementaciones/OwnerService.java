package com.familiar.paseadog.paseadogAPI.service.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Owner;
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IOwnerRepository;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IOwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

@Service
public class OwnerService implements IOwnerService {

    @Autowired
    private IOwnerRepository ownerRepository;

    @Override
    public MessageResponse registerOwner(Owner owner) throws ExecutionException, InterruptedException {
        if (owner.getName() == null || owner.getName().isBlank()) {
            return new MessageResponse("400", "El campo nombre es Obligatorio", null, null);
        } else {
            return new MessageResponse("200", "Propietario creado exitosamente", ownerRepository.create(owner, null), owner);
        }
    }

    @Override
    public Object getOwnerById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank()) {
            return new MessageResponse("400", "Id es obligatorio", null, null);
        } else {
            Owner owner = ownerRepository.getById(id);
            return Objects.requireNonNullElseGet(owner, () -> new MessageResponse("404", "Propietario no encontrado", null, null));
        }
    }

    @Override
    public List<Owner> getListOwners() throws ExecutionException, InterruptedException {
        return ownerRepository.getAll();
    }

    @Override
    public Object deleteOwnerById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank()) {
            return new MessageResponse("400", "Id es obligatorio", null, null);
        } else {
            if (ownerRepository.delete(id)) {
                return new MessageResponse("200", "Propietario borrado exitosamente", id, null);
            } else {
                return new MessageResponse("404", "Propietario no encontrado", id, null);
            }
        }
    }
}