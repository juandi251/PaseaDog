package com.familiar.paseadog.paseadogAPI.domain;

import com.google.cloud.firestore.annotation.Exclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.HashMap;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Route {

    @Exclude
    private String id;
    private String name;
    private String zone;
    private double distance;
    private String description;
    private boolean state;

    // Method for exclude id in firestore
    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("zone", zone);
        map.put("distance", distance);
        map.put("description", description);
        map.put("state", state);
        return map;
    }
}