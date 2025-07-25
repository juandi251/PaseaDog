package com.familiar.paseadog.paseadogAPI.repository.implementaciones;


import com.familiar.paseadog.paseadogAPI.domain.Usuario;
import com.familiar.paseadog.paseadogAPI.repository.FirestoreBaseRepository;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IUsuarioRepository;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Repository;

import java.util.concurrent.ExecutionException;

@Repository
public class UsuarioRepository extends FirestoreBaseRepository<Usuario> implements IUsuarioRepository {

    private static final String COLLECTION_NAME = "usuarios";


    @Override
    protected String getCollectionName() {
        return "users";
    }


    @Override
    protected Class<Usuario> getEntityClass() {
        return Usuario.class;
    }

    @Override
    public Usuario findByEmail(String email) throws ExecutionException, InterruptedException {
        Firestore db = FirestoreClient.getFirestore();
        CollectionReference usuarios = db.collection(COLLECTION_NAME);
        Query query = usuarios.whereEqualTo("email", email).limit(1);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();
        if (!querySnapshot.get().isEmpty()) {
            DocumentSnapshot doc = querySnapshot.get().getDocuments().get(0);
            return doc.toObject(Usuario.class);
        }
        return null;
    }


}
