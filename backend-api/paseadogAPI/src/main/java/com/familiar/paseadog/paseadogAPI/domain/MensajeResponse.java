package com.familiar.paseadog.paseadogAPI.domain;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MensajeResponse {
    private String codigoRespuesta;
    private String mensajeRespuesta;
    private String uuiEntidad;
}
