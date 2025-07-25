package com.familiar.paseadog.paseadogAPI.service.implementaciones;


import com.familiar.paseadog.paseadogAPI.domain.Usuario;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IUsuarioRepository;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutionException;

@Service
public class UsuarioService implements IUsuarioService {

    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Override
    public Usuario obtenerPorEmail(String email) throws ExecutionException, InterruptedException {
        return usuarioRepository.findByEmail(email);
    }

    @Override
    public String registrarUsuario(Usuario usuario) throws ExecutionException, InterruptedException {
        if (usuario.getEmail() == null || usuario.getEmail() .isBlank())
        {
            return "el correo es necesario";
        }else {
            return "usuario creado con el uuid ="+usuarioRepository.create(usuario, null);
        }
    }
}
