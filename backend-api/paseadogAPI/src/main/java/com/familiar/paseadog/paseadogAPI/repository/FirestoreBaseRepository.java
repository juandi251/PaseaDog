package com.familiar.paseadog.paseadogAPI.repository;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public abstract class FirestoreBaseRepository<T> {

    @Autowired
    protected Firestore firestore;

    protected abstract String getCollectionName();

    protected abstract Class<T> getEntityClass();

    public String create(T entity, String id) throws ExecutionException, InterruptedException {
        DocumentReference docRef = (id == null || id.isBlank())
                ? firestore.collection(getCollectionName()).document()
                : firestore.collection(getCollectionName()).document(id);

        ApiFuture<WriteResult> write = docRef.set(entity);
        write.get(); // Esperar escritura
        return docRef.getId();
    }

    public T getById(String id) throws ExecutionException, InterruptedException {
        DocumentReference docRef = firestore.collection(getCollectionName()).document(id);
        DocumentSnapshot snapshot = docRef.get().get();
        if (!snapshot.exists()) return null;
        T obj = snapshot.toObject(getEntityClass());
        if (obj != null) {
            // Si tu clase tiene setId, podrías hacer un cast/reflexión; aquí lo omito por simplicidad
        }
        return obj;
    }

    public List<T> getAll() throws ExecutionException, InterruptedException {
        ApiFuture<QuerySnapshot> future = firestore.collection(getCollectionName()).get();
        List<QueryDocumentSnapshot> docs = future.get().getDocuments();
        List<T> items = new ArrayList<>();
        for (QueryDocumentSnapshot doc : docs) {
            T obj = doc.toObject(getEntityClass());
            items.add(obj);
        }
        return items;
    }

    public void delete(String id) throws ExecutionException, InterruptedException {
        ApiFuture<WriteResult> write = firestore.collection(getCollectionName()).document(id).delete();
        write.get();
    }
}
