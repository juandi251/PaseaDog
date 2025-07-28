package com.familiar.paseadog.paseadogAPI.service.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Mascota;
import com.familiar.paseadog.paseadogAPI.domain.MensajeResponse;
import com.familiar.paseadog.paseadogAPI.domain.Usuario;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IMascotaService {
    List<Mascota> consultarMascotasPorRaza(String raza) throws ExecutionException, InterruptedException;
    MensajeResponse registrarMascota(Mascota mascota) throws ExecutionException, InterruptedException;
}
