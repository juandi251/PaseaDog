package com.familiar.paseadog.paseadogAPI.service.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Route;
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IRouteRepository;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

@Service
public class RouteService implements IRouteService {

    @Autowired
    private IRouteRepository routeRepository;

    @Override
    public MessageResponse registerRoute(Route route) throws ExecutionException, InterruptedException {
        if (route.getName() == null || route.getName() .isBlank())
        {
            return new MessageResponse("400","El campo nombre es Obligatorio",null,null);
        }else {
            return  new MessageResponse("200","Ruta creada exitosamente",routeRepository.create(route, null),route);
        }
    }

    @Override
    public Object getRouteById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank())
        {
            return new MessageResponse("400","Id es obligatorio",null,null);
        }else {
            Route route = routeRepository.getById(id);
            return Objects.requireNonNullElseGet(route, () -> new MessageResponse("404", "Ruta no encontrada", null, null));

        }
    }

    @Override
    public List<Route> getListRoutes() throws ExecutionException, InterruptedException {
        return routeRepository.getAll();
    }

    @Override
    public Object deleteRouteById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank())
        {
            return new MessageResponse("400","Id es obligatorio",null,null);
        }else {
            if(routeRepository.delete(id)) {
                return new MessageResponse("200", "Ruta borrada exitosamente", id, null);
            }else{
                return new MessageResponse("404", "Ruta no encontrada", id, null);
            }
        }
    }

    @Override
    public List<Route> getRoutesbyZone(String zone) throws ExecutionException, InterruptedException {
        return routeRepository.getRoutesbyZone(zone);
    }
}