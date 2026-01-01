package com.example.controller;

import com.example.dto.OrdenDTO;
import com.example.service.OrdenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {
    
    @Autowired
    private OrdenService ordenService;
    
    // CREATE
    @PostMapping
    public ResponseEntity<OrdenDTO> crearOrden(@Valid @RequestBody OrdenDTO ordenDTO) {
        OrdenDTO nuevaOrden = ordenService.crearOrden(ordenDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaOrden);
    }
    
    // READ ALL
    @GetMapping
    public ResponseEntity<List<OrdenDTO>> obtenerTodasLasOrdenes() {
        List<OrdenDTO> ordenes = ordenService.obtenerTodasLasOrdenes();
        return ResponseEntity.ok(ordenes);
    }
    
    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<OrdenDTO> obtenerOrdenPorId(@PathVariable Long id) {
        return ordenService.obtenerOrdenPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<OrdenDTO> actualizarOrden(
            @PathVariable Long id,
            @Valid @RequestBody OrdenDTO ordenDTO) {
        try {
            OrdenDTO ordenActualizada = ordenService.actualizarOrden(id, ordenDTO);
            return ResponseEntity.ok(ordenActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarOrden(@PathVariable Long id) {
        try {
            ordenService.eliminarOrden(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // BÚSQUEDAS ESPECÍFICAS
    
    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<OrdenDTO>> buscarPorPaciente(@PathVariable Integer pacienteId) {
        List<OrdenDTO> ordenes = ordenService.buscarPorPacienteId(pacienteId);
        return ResponseEntity.ok(ordenes);
    }
    
    @GetMapping("/numero/{numeroOrden}")
    public ResponseEntity<OrdenDTO> buscarPorNumeroOrden(@PathVariable String numeroOrden) {
        return ordenService.buscarPorNumeroOrden(numeroOrden)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<OrdenDTO>> buscarPorFecha(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        List<OrdenDTO> ordenes = ordenService.buscarPorFecha(fecha);
        return ResponseEntity.ok(ordenes);
    }
    
    @GetMapping("/fecha-rango")
    public ResponseEntity<List<OrdenDTO>> buscarEntreFechas(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        List<OrdenDTO> ordenes = ordenService.buscarEntreFechas(inicio, fin);
        return ResponseEntity.ok(ordenes);
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<OrdenDTO>> buscarPorNombre(@RequestParam String nombre) {
        List<OrdenDTO> ordenes = ordenService.buscarPorNombre(nombre);
        return ResponseEntity.ok(ordenes);
    }
    
    @GetMapping("/existe/{numeroOrden}")
    public ResponseEntity<Boolean> existeNumeroOrden(@PathVariable String numeroOrden) {
        boolean existe = ordenService.existeNumeroOrden(numeroOrden);
        return ResponseEntity.ok(existe);
    }
    
    @GetMapping("/contar/paciente/{pacienteId}")
    public ResponseEntity<Long> contarOrdenesPorPaciente(@PathVariable Integer pacienteId) {
        long cantidad = ordenService.contarOrdenesPorPaciente(pacienteId);
        return ResponseEntity.ok(cantidad);
    }
}
