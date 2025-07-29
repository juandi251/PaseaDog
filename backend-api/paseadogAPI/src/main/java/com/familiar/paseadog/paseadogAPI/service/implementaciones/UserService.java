package com.familiar.paseadog.paseadogAPI.service.implementaciones;


import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.domain.User;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IUserRepository;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

@Service
public class UserService implements IUserService {

    @Autowired
    private IUserRepository userRepository;

    @Override
    public MessageResponse registerUser(User user) throws ExecutionException, InterruptedException {
        if (user.getEmail() == null || user.getEmail() .isBlank())
        {
            return new MessageResponse("400","Correo Obligatorio",null,null);
        }else {
            return  new MessageResponse("200","Usuario creado exitosamente",userRepository.create(user, null),user);
        }
    }

    @Override
    public Object getUserById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank())
        {
            return new MessageResponse("400","Id es obligatorio",null,null);
        }else {
            User user = userRepository.getById(id);
            return Objects.requireNonNullElseGet(user, () -> new MessageResponse("404", "Usuario no encontrado", null, null));

        }
    }

    @Override
    public List<User> getListUsers() throws ExecutionException, InterruptedException {
        return userRepository.getAll();
    }

    @Override
    public Object deleteUserbyId(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank())
        {
            return new MessageResponse("400","Id es obligatorio",null,null);
        }else {
            if(userRepository.delete(id)) {
                return new MessageResponse("200", "Usuario borrado exitosamente", id, null);
            }else{
                return new MessageResponse("404", "Usuario no encontrado", id, null);
            }
        }
    }

    @Override
    public Object getUserbyEmail(String email) throws ExecutionException, InterruptedException {
        if (email == null || email.isBlank())
        {
            return new MessageResponse("400","Id es obligatorio",null,null);
        }else{
            return userRepository.findByEmail(email);
        }
    }





}
