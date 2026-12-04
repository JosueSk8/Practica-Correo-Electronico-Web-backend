package com.ipn.mx.correo7cm2.modelo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta cuando la peticion no se pudo atender")
public record RespuestaError(
        @Schema(example = "error") String estado,
        @Schema(example = "El archivo adjunto es obligatorio") String mensaje) {
}
