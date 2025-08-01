package com.familiar.paseadog.paseadogAPI.domain;

import lombok.*;
import com.google.cloud.firestore.annotation.Exclude;

import java.util.HashMap;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Exclude
    private String id;
    private String typeIdentification;
    private String numberIdentification;
    private String firstName;
    private String lastName;
    private String cellphone;
    private Boolean status;
    private String nickname;
    private String typeUser;
    private String email;

    // Method for exclude id in firestore
    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("typeIdentification", typeIdentification);
        map.put("numberIdentification", numberIdentification);
        map.put("firstName", firstName);
        map.put("lastName", lastName);
        map.put("cellphone", cellphone);
        map.put("status", status);
        map.put("nickname", nickname);
        map.put("typeUser", typeUser);
        map.put("email", email);
        return map;
    }
}
