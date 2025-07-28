package com.familiar.paseadog.paseadogAPI.repository.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Mascota;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IMascotaRepository {
    String  create(Mascota mascota, String id) throws ExecutionException, InterruptedException;
    List<Mascota> getPetsbyRaza(String raza) throws ExecutionException, InterruptedException;
}
