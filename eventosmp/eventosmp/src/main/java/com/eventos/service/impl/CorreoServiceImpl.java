package com.eventos.service.impl;

import com.eventos.service.CorreoService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class CorreoServiceImpl implements CorreoService {

    private final JavaMailSender mailSender;

    public CorreoServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviarCorreoBienvenida(String destino, String nombre) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(destino);
            mensaje.setSubject("Bienvenido a la plataforma de eventos");
            mensaje.setText("Hola " + nombre + ", tu usuario fue creado correctamente.");
            mailSender.send(mensaje);
        } catch (Exception e) {
            System.out.println("No se pudo enviar el correo: " + e.getMessage());
        }
    }
}
