package com.familiar.paseadog.paseadogAPI.service.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.MessageResponse;
import com.familiar.paseadog.paseadogAPI.domain.Badge;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IBadgeRepository;
import com.familiar.paseadog.paseadogAPI.service.interfaces.IBadgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

@Service
public class BadgeService implements IBadgeService {

    @Autowired
    private IBadgeRepository badgeRepository;

    @Override
    public MessageResponse registerBadge(Badge badge) throws ExecutionException, InterruptedException {
        if (badge.getName() == null || badge.getName().isBlank()) {
            return new MessageResponse("400", "El campo nombre es Obligatorio", null, null);
        } else {
            String badgeId = badgeRepository.create(badge, null);
            badge.setId(badgeId); // Aseguramos que el ID se asigne al objeto que se devuelve en el MessageResponse
            return new MessageResponse("200", "Insignia creada exitosamente", badgeId, badge);
        }
    }

    @Override
    public Object getBadgeById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank()) {
            return new MessageResponse("400", "Id es obligatorio", null, null);
        } else {
            Badge badge = badgeRepository.getById(id);
            if (badge != null) {
                badge.setId(id); // Aseguramos que el ID se establezca
            }
            return Objects.requireNonNullElseGet(badge, () -> new MessageResponse("404", "Insignia no encontrada", null, null));
        }
    }

    @Override
    public List<Badge> getListBadges() throws ExecutionException, InterruptedException {
        return badgeRepository.getAll();
    }

    @Override
    public Object deleteBadgeById(String id) throws ExecutionException, InterruptedException {
        if (id == null || id.isBlank()) {
            return new MessageResponse("400", "Id es obligatorio", null, null);
        } else {
            boolean deleted = badgeRepository.delete(id);
            if (deleted) {
                return new MessageResponse("200", "Insignia borrada exitosamente", id, null);
            } else {
                return new MessageResponse("404", "Insignia no encontrada", id, null);
                   }
               }
     }
}