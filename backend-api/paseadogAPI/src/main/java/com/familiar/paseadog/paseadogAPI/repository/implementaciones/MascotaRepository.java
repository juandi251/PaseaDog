package com.familiar.paseadog.paseadogAPI.repository.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Mascota;
import com.familiar.paseadog.paseadogAPI.domain.Usuario;
import com.familiar.paseadog.paseadogAPI.repository.FirestoreBaseRepository;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IMascotaRepository;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class MascotaRepository  extends FirestoreBaseRepository<Mascota> implements IMascotaRepository {
    @Override
    protected String getCollectionName() {
        return "pets";
    }


    @Override
    protected Class<Mascota> getEntityClass() {
        return Mascota.class;
    }


    @Override
    public List<Mascota> getPetsbyRaza(String raza) throws ExecutionException, InterruptedException {
        Firestore db = FirestoreClient.getFirestore();
        CollectionReference mascota = db.collection(getCollectionName());
        Query query = mascota.whereEqualTo("raza", raza);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();

        List<QueryDocumentSnapshot> documents = querySnapshot.get().getDocuments();
        List<Mascota> mascotas = new ArrayList<>();

        for (DocumentSnapshot doc : documents) {
            Mascota pet = doc.toObject(Mascota.class);
            mascotas.add(pet);
        }

        return mascotas;
    }
}
