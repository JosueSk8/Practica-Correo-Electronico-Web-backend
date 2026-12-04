package com.ipn.mx.correo7cm2.servicio;

import org.springframework.web.multipart.MultipartFile;

public interface CorreoService {

    void enviarConAdjunto(String destinatario, String asunto, String mensaje, MultipartFile archivo);
}
