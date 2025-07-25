package com.familiar.paseadog.paseadogAPI.repository.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Usuario;

import java.util.concurrent.ExecutionException;

public interface IUsuarioRepository  {
    Usuario findByEmail(String email) throws ExecutionException, InterruptedException;
    String  create(Usuario usuario, String id) throws ExecutionException, InterruptedException;
}