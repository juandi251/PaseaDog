package com.familiar.paseadog.paseadogAPI.repository.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Pet;
import com.familiar.paseadog.paseadogAPI.repository.FirestoreBaseRepository;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IPetRepository;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class PetRepository extends FirestoreBaseRepository<Pet> implements IPetRepository {
    @Override
    protected String getCollectionName() {
        return "pets";
    }


    @Override
    protected Class<Pet> getEntityClass() {
        return Pet.class;
    }



    @Override
    public List<Pet> getPetsbyBreed(String breed) throws ExecutionException, InterruptedException {
        Firestore db = FirestoreClient.getFirestore();
        CollectionReference mascota = db.collection(getCollectionName());
        Query query = mascota.whereEqualTo("breed", breed);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();

        List<QueryDocumentSnapshot> documents = querySnapshot.get().getDocuments();
        List<Pet> pets = new ArrayList<>();

        for (DocumentSnapshot doc : documents) {
            Pet pet = doc.toObject(Pet.class);
            pet.setId(doc.getId()); // aquí sí asignamos el UUID
            pets.add(pet);
        }

        return pets;
    }
}
