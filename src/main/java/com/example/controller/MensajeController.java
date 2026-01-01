package com.example.controller;

import com.example.dto.MensajeRequest;
import com.example.dto.MensajeResponse;
import com.example.service.MensajeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {

    @Autowired
    private MensajeService mensajeService;

    /**
     * Ejemplo: GET /api/mensajes/hola
     */
    @GetMapping("/{texto}")
    public ResponseEntity<MensajeResponse> obtenerMensajePath(@PathVariable String texto) {
        String resultado = mensajeService.procesarMensaje(texto);
        return ResponseEntity.ok(new MensajeResponse(resultado));
    }

    /**
     * Ejemplo: POST /api/mensajes/simple
     */
    @PostMapping("/simple")
    public ResponseEntity<String> procesarMensajeSimple(@RequestBody MensajeRequest request) {
        String resultado = mensajeService.procesarMensaje(request.getMensaje());
        return ResponseEntity.ok(resultado);
    }

}
