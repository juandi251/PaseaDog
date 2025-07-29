package com.familiar.paseadog.paseadogAPI.domain;
import lombok.*;

import javax.swing.text.html.parser.Entity;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageResponse {
    private String codigoRespuesta;
    private String mensajeRespuesta;
    private String uuiEntidad;
    private Object entidad;
}
