package com.familiar.paseadog.paseadogAPI.repository.implementaciones;

import com.familiar.paseadog.paseadogAPI.domain.Route;
import com.familiar.paseadog.paseadogAPI.repository.FirestoreBaseRepository;
import com.familiar.paseadog.paseadogAPI.repository.interfaces.IRouteRepository;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class RouteRepository extends FirestoreBaseRepository<Route> implements IRouteRepository {
    @Override
    protected String getCollectionName() {
        return "routes";
    }

    @Override
    protected Class<Route> getEntityClass() {
        return Route.class;
    }

    // create, getById, getAll y delete se heredan de FirestoreBaseRepository

    @Override
    public List<Route> getRoutesbyZone(String zone) throws ExecutionException, InterruptedException {
        Firestore db = FirestoreClient.getFirestore();
        CollectionReference routesCollection = db.collection(getCollectionName());
        Query query = routesCollection.whereEqualTo("zone", zone);
        ApiFuture<QuerySnapshot> querySnapshot = query.get();

        List<QueryDocumentSnapshot> documents = querySnapshot.get().getDocuments();
        List<Route> routes = new ArrayList<>();

        for (DocumentSnapshot doc : documents) {
            Route route = doc.toObject(Route.class);
            route.setId(doc.getId()); // Aquí asignamos el ID, igual que en PetRepository
            routes.add(route);
        }

        return routes;
    }
}