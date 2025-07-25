package com.familiar.paseadog.paseadogAPI.domain;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    private String tipoIdentificacion;
    private String numeroIdentificacion;
    private String nombre;
    private String telefono;
    private Boolean estado;
    private String nickname;
    private String tipoUsuario;
    private String email;
}
