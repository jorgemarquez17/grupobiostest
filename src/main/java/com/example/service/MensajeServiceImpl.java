package com.example.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MensajeServiceImpl implements MensajeService {

    @Override
    public String procesarMensaje(String mensaje) {
        return "Mensaje recibido: " + mensaje;
    }

    @Override
    public LocalDateTime edadPaciente() {
        return null;
    }


}
