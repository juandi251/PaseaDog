package com.familiar.paseadog.paseadogAPI.repository.interfaces;

import com.familiar.paseadog.paseadogAPI.domain.Badge;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface IBadgeRepository {
    String create(Badge badge, String id) throws ExecutionException, InterruptedException;
    Badge getById(String id) throws ExecutionException, InterruptedException;
    List<Badge> getAll() throws ExecutionException, InterruptedException;
    boolean delete(String id) throws ExecutionException, InterruptedException;

    // Métodos específicos si los necesitas, ej: List<Badge> getBadgesByStatus(String status)
}