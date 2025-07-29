package com.familiar.paseadog.paseadogAPI.repository;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.Method;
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


        Object dataToSave;
        try {
            Method toFirestoreMap = getEntityClass().getMethod("toFirestoreMap");
            dataToSave = toFirestoreMap.invoke(entity);
        } catch (NoSuchMethodException e) {
            dataToSave = entity;
        } catch (Exception e) {
            throw new RuntimeException("Error converting entity to Firestore map", e);
        }

        ApiFuture<WriteResult> write = docRef.set(dataToSave);
        write.get();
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
            try {
                getEntityClass()
                        .getMethod("setId", String.class)
                        .invoke(obj, doc.getId());
            } catch (Exception e) {

            }
            items.add(obj);
        }
        return items;
    }

    public boolean delete(String id) throws ExecutionException, InterruptedException {
        DocumentReference docRef = firestore.collection(getCollectionName()).document(id);

        // Transacción para verificar y borrar atómicamente
        return firestore.runTransaction(transaction -> {
            DocumentSnapshot snapshot = transaction.get(docRef).get();
            if (snapshot.exists()) {
                transaction.delete(docRef);
                return true;
            }
            return false;
        }).get();
    }
}
