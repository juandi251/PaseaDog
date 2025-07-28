package com.familiar.paseadog.paseadogAPI.domain;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mascota {

    private String raza;
    private String sexo;
    private String nombre;
    private String fechaNacimiento;
    private String peso;
    //private String uuidPropietario
}
