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
public class Owner {

    @Exclude
    private String id;
    private String name;
    private String nick;
    private String dateBirth;
    private String address;
    private String cellphone;
    private boolean state;

    // Method for exclude id in firestore
    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("nick", nick);
        map.put("dateBirth", dateBirth);
        map.put("address", address);
        map.put("cellphone", cellphone);
        map.put("state", state);
        return map;
    }
}