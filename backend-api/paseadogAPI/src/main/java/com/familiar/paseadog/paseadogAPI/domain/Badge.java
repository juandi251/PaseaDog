package com.familiar.paseadog.paseadogAPI.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.google.cloud.firestore.annotation.Exclude;

import java.util.HashMap;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Badge {

    @Exclude
    private String id; // UUID del documento en Firestore
    private String name; // Nombre de la insignia
    private String description; // Descripción de la insignia
    private String status; // Estado (e.g., "Activa", "Inactiva", "Pendiente")

    // Método para excluir 'id' en Firestore, si se usa este patrón
    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("description", description);
        map.put("status", status);
        return map;
   }
}