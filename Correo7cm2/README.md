# Correo7CM2 - Envio de correos con Spring Boot y Gmail

Spring Boot 4.1.1, Java 17, Maven, JavaMailSender y Springdoc OpenAPI (Swagger UI).

## Antes de ejecutar
1. Activa la verificacion en dos pasos en tu cuenta de Google.
2. Genera una "Contrasena de aplicacion" (https://myaccount.google.com/apppasswords).
3. Define las variables de entorno (PowerShell), sin espacios en la contrasena:

    $env:GMAIL_USER="tucorreo@gmail.com"
    $env:GMAIL_APP_PASSWORD="abcdefghijklmnop"

## Ejecutar
    .\mvnw.cmd spring-boot:run

- Swagger UI:  http://localhost:8084/swagger-ui.html
- OpenAPI JSON: http://localhost:8084/v3/api-docs

## Probar con curl (PowerShell)
    curl.exe -X POST http://localhost:8084/api/email/send `
      -F "destinatario=destino@gmail.com" `
      -F "asunto=Prueba" `
      -F "mensaje=Hola desde Spring Boot" `
      -F "archivo=@C:\ruta\al\archivo.pdf"
