package com.familiar.paseadog.paseadogAPI.controllers;

import com.familiar.paseadog.paseadogAPI.domain.MensajeResponse;
import com.familiar.paseadog.paseadogAPI.domain.Mascota;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IMascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin
public class MascotaController {

    @Autowired
    private IMascotaService mascotaService;

    @GetMapping("/razas/{raza}")
    public List<Mascota> consultarMascotasporRaza(@PathVariable String raza) throws ExecutionException, InterruptedException {
        return mascotaService.consultarMascotasPorRaza(raza);
    }

    @PostMapping("/registro")
    public MensajeResponse registrarUsuario(@RequestBody Mascota mascota) throws ExecutionException, InterruptedException {
        return mascotaService.registrarMascota(mascota);
    }
}
