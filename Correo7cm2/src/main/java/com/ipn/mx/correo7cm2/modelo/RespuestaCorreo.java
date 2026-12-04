package com.ipn.mx.correo7cm2.modelo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta cuando el correo se envia correctamente")
public record RespuestaCorreo(
        @Schema(example = "ok") String estado,
        @Schema(example = "Correo enviado correctamente") String mensaje,
        @Schema(example = "alumno@gmail.com") String destinatario,
        @Schema(example = "reporte.pdf") String archivo) {
}
