package com.familiar.paseadog.paseadogAPI.repository.implementaciones;


import com.familiar.paseadog.paseadogAPI.domain.User;
import com.familiar.paseadog.paseadogAPI.repository.FirestoreBaseRepository;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IUserRepository;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Repository;

import java.util.concurrent.ExecutionException;

@Repository
public class UserRepository extends FirestoreBaseRepository<User> implements IUserRepository {



    @Override
    protected String getCollectionName() {
        return "users";
    }


    @Override
    protected Class<User> getEntityClass() {
        return User.class;
    }


    @Override
    public User findByEmail(String email) throws ExecutionException, InterruptedException {
        Firestore db = FirestoreClient.getFirestore();
        CollectionReference usuarios = db.collection(getCollectionName());
        Query query = usuarios.whereEqualTo("email", email).limit(1);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();
        if (!querySnapshot.get().isEmpty()) {
            DocumentSnapshot doc = querySnapshot.get().getDocuments().get(0);
            return doc.toObject(User.class);
        }
        return null;
    }


}
