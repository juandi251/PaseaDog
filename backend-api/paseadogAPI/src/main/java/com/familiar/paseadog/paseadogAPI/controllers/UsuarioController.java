package com.familiar.paseadog.paseadogAPI.controllers;


import com.familiar.paseadog.paseadogAPI.domain.MensajeResponse;
import com.familiar.paseadog.paseadogAPI.domain.Usuario;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin
public class UsuarioController {

    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("/email/{email}")
    public Usuario obtenerPorEmail(@PathVariable String email) throws ExecutionException, InterruptedException {
        return usuarioService.obtenerPorEmail(email);
    }

    @PostMapping("/registro")
    public MensajeResponse registrarUsuario(@RequestBody Usuario usuario) throws ExecutionException, InterruptedException {
        return usuarioService.registrarUsuario(usuario);
    }
}
