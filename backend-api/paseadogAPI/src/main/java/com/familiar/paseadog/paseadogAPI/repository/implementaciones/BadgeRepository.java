package com.familiar.paseadog.paseadogAPI.repository.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Badge;
import com.familiar.paseadog.paseadogAPI.repository.FirestoreBaseRepository;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IBadgeRepository;
import org.springframework.stereotype.Repository;

@Repository
public class BadgeRepository extends FirestoreBaseRepository<Badge> implements IBadgeRepository {

    @Override
    protected String getCollectionName() {
        return "badges";
    }

    @Override
    protected Class<Badge> getEntityClass() {
        return Badge.class;
    }

    // Si tuvieras métodos específicos en IBadgeRepository (ej. getBadgesByStatus), irían aquí:
    // @Override
    // public List<Badge> getBadgesByStatus(String status) throws ExecutionException, InterruptedException {
    //     // Lógica usando 'firestore'
    //     Firestore db = firestore;
    //     // ... (implementación similar a getPetsbyBreed en PetRepository)// }
}