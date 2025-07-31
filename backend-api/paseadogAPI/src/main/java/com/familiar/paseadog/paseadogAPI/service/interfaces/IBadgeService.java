package com.familiar.paseadog.paseadogAPI.service.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Badge; // Importar la clase Badge
import com.familiar.paseadog.paseadogAPI.domain.MessageResponse; // Importar MessageResponse

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IBadgeService {
    // Definición de métodos comunes, siguiendo el patrón de IUserService
    MessageResponse registerBadge(Badge badge) throws ExecutionException, InterruptedException;
    Object getBadgeById(String id) throws ExecutionException, InterruptedException;
    List<Badge> getListBadges() throws ExecutionException, InterruptedException;
    Object deleteBadgeById(String id) throws ExecutionException, InterruptedException;

    // Puedes añadir otros métodos específicos para Badge aquí si César los necesita.
    // Por ejemplo:
    // List<Badge> getBadgesByStatus(String status) throws ExecutionException, InterruptedException;
}