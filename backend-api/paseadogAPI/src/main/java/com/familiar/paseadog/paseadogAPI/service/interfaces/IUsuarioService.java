package com.familiar.paseadog.paseadogAPI.service.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Usuario;

import java.util.concurrent.ExecutionException;

public interface IUsuarioService {
    Usuario obtenerPorEmail(String email) throws ExecutionException, InterruptedException;
    String registrarUsuario(Usuario usuario) throws ExecutionException, InterruptedException;
}