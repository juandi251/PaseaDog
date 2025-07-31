package com.familiar.paseadog.paseadogAPI.controllers;

import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.domain.Badge; // Importar Badge
import com.familiar.paseadog.paseadogAPI.service.interfaces.IBadgeService; // Importar IBadgeService
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/badges") // URL base para las insignias
@CrossOrigin // Permitir peticiones desde cualquier origen (ajustar si se necesita más seguridad)
public class BadgeController {

    @Autowired
    private IBadgeService badgeService; // Inyectar IBadgeService

    @PostMapping("/register")
    public MessageResponse registerBadge(@RequestBody Badge badge) throws ExecutionException, InterruptedException {
        return badgeService.registerBadge(badge);
    }

    @GetMapping("/badge/{id}") // "/badge" para consistencia con la entidad
    public Object getBadgeById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return badgeService.getBadgeById(id);
    }

    @GetMapping("/list")
    public List<Badge> getListBadges() throws ExecutionException, InterruptedException {
        return badgeService.getListBadges();
    }

    @DeleteMapping("/badge/{id}") // "/badge"
    public Object deleteBadgeById(@PathVariable String id) throws ExecutionException, InterruptedException {
        return badgeService.deleteBadgeById(id);
    }

    // Si tuvieras un método específico en IBadgeService, iría aquí:
    // @GetMapping("/status/{status}") // Ejemplo: obtener insignias por estado
    // public List<Badge> getBadgesByStatus(@PathVariable String status) throws ExecutionException, InterruptedException {
    //     return badgeService.getBadgesByStatus(status);
//}
}