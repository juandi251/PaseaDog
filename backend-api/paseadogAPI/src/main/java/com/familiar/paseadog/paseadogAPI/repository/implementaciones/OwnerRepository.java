package com.familiar.paseadog.paseadogAPI.repository.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Owner;
import com.familiar.paseadog.paseadogAPI.repository.FirestoreBaseRepository;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IOwnerRepository;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class OwnerRepository extends FirestoreBaseRepository<Owner> implements IOwnerRepository {

    // No hay constructor explícito, ya que la clase base no lo requiere de esta forma
    // y usa los métodos abstractos para obtener la colección y la clase de entidad.

    @Override
    protected String getCollectionName() {
        return "owners";
    }

    @Override
    protected Class<Owner> getEntityClass() {
        return Owner.class;
    }

    // Aquí se implementarían los métodos personalizados de IOwnerRepository si los hubiera.
    // Por ahora, como no hay, solo con el extends y el implements es suficiente.
}