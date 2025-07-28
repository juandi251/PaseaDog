package com.familiar.paseadog.paseadogAPI.service.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Mascota;
import com.familiar.paseadog.paseadogAPI.domain.MensajeResponse;
    import com.familiar.paseadog.paseadogAPI.repository.interfaces.IMascotaRepository;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IMascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
public class MascotaService implements IMascotaService {
    @Autowired
    private IMascotaRepository mascotaRepository;


    @Override
    public List<Mascota> consultarMascotasPorRaza(String raza) throws ExecutionException, InterruptedException {
        //implementar que la raza recibida sea una raza valida de mi listado de razas
        return mascotaRepository.getPetsbyRaza(raza);
    }

    @Override
    public MensajeResponse registrarMascota(Mascota mascota) throws ExecutionException, InterruptedException {
        if (mascota.getNombre() == null || mascota.getNombre() .isBlank())
        {
            return new MensajeResponse("400","El campo nombre es Obligatorio",null);
        }else {
            return  new MensajeResponse("200","Mascota creada exitosamente",mascotaRepository.create(mascota, null));
        }
    }
}
