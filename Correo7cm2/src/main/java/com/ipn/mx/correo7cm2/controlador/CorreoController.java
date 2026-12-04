package com.ipn.mx.correo7cm2.controlador;

import com.ipn.mx.correo7cm2.modelo.RespuestaCorreo;
import com.ipn.mx.correo7cm2.modelo.RespuestaError;
import com.ipn.mx.correo7cm2.servicio.CorreoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/email")
@Tag(name = "Correo electronico", description = "Envio de correos con archivo adjunto")
public class CorreoController {

    private final CorreoService servicio;

    public CorreoController(CorreoService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Enviar un correo con archivo adjunto",
            description = "Recibe los datos del correo y un archivo (PDF, imagen, etc.) en formato "
                    + "multipart/form-data y los envia por SMTP usando la cuenta de Gmail configurada.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Correo enviado correctamente",
                    content = @Content(schema = @Schema(implementation = RespuestaCorreo.class))),
            @ApiResponse(responseCode = "400", description = "Datos incompletos o invalidos (falta el adjunto, correo mal escrito, etc.)",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "413", description = "El archivo supera el tamano maximo de 10 MB",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class))),
            @ApiResponse(responseCode = "500", description = "Error al enviar el correo (credenciales o conexion con Gmail)",
                    content = @Content(schema = @Schema(implementation = RespuestaError.class)))
    })
    @PostMapping(value = "/send", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<RespuestaCorreo> enviar(
            @Parameter(description = "Correo del destinatario", example = "alumno@gmail.com")
            @RequestParam("destinatario") String destinatario,
            @Parameter(description = "Asunto del correo", example = "Entrega de practica")
            @RequestParam("asunto") String asunto,
            @Parameter(description = "Cuerpo del mensaje", example = "Hola, te envio el archivo solicitado.")
            @RequestParam("mensaje") String mensaje,
            @Parameter(description = "Archivo adjunto obligatorio (PDF, imagen, etc.)")
            @RequestParam("archivo") MultipartFile archivo) {

        servicio.enviarConAdjunto(destinatario, asunto, mensaje, archivo);

        RespuestaCorreo respuesta = new RespuestaCorreo("ok", "Correo enviado correctamente",
                destinatario, archivo.getOriginalFilename());
        return ResponseEntity.ok(respuesta);
    }
}
