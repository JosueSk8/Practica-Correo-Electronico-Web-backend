package com.ipn.mx.correo7cm2.servicio;

import com.ipn.mx.correo7cm2.excepciones.CorreoException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.regex.Pattern;

@Service
public class CorreoServiceImpl implements CorreoService {

    private static final Pattern FORMATO_CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    private final JavaMailSender mailSender;
    private final String remitente;

    public CorreoServiceImpl(JavaMailSender mailSender,
                             @Value("${spring.mail.username:}") String remitente) {
        this.mailSender = mailSender;
        this.remitente = remitente;
    }

    @Override
    public void enviarConAdjunto(String destinatario, String asunto, String mensaje, MultipartFile archivo) {
        validar(destinatario, asunto, mensaje, archivo);

        String nombreArchivo = archivo.getOriginalFilename() != null ? archivo.getOriginalFilename() : "adjunto";
        String tipo = archivo.getContentType() != null ? archivo.getContentType() : "application/octet-stream";

        try {
            MimeMessage correo = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(correo, true, "UTF-8");
            helper.setFrom(remitente);
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(mensaje);
            helper.addAttachment(nombreArchivo, new ByteArrayResource(archivo.getBytes()), tipo);
            mailSender.send(correo);
        } catch (MessagingException | IOException | MailException e) {
            throw new CorreoException("No se pudo enviar el correo: " + e.getMessage(), e);
        }
    }

    private void validar(String destinatario, String asunto, String mensaje, MultipartFile archivo) {
        if (remitente == null || remitente.isBlank()) {
            throw new CorreoException("El servidor no tiene configurada la cuenta de Gmail (variable GMAIL_USER)");
        }
        if (destinatario == null || !FORMATO_CORREO.matcher(destinatario.trim()).matches()) {
            throw new IllegalArgumentException("El destinatario no es un correo valido");
        }
        if (asunto == null || asunto.isBlank()) {
            throw new IllegalArgumentException("El asunto no puede estar vacio");
        }
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacio");
        }
        if (archivo == null || archivo.isEmpty()) {
            throw new IllegalArgumentException("El archivo adjunto es obligatorio");
        }
    }
}
