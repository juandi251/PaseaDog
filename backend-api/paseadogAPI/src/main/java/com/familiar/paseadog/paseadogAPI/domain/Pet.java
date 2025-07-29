package com.familiar.paseadog.paseadogAPI.domain;

import lombok.*;
import com.google.cloud.firestore.annotation.Exclude;

import java.util.HashMap;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pet {

    @Exclude
    private String id; //este es el uuid de el documento
    private String breed; //raza
    private String gender; //sexo
    private String name; //nombre
    private String dateBirth;//fecha de nacimiento
    private String weight; //peso
    //private String uuidPropietario

    // Method for exclude id in firestore
    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("breed", breed);
        map.put("gender", gender);
        map.put("name", name);
        map.put("dateBirth", dateBirth);
        map.put("weight", weight);
        return map;
    }
}
