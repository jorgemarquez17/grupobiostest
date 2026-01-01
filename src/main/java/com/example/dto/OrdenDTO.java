package com.example.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class OrdenDTO {
    
    private Long id;
    
    private LocalDate fechaOrden;
    
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    private String numeroOrden;
    
    private Integer pacienteId;
    
    // Constructores
    public OrdenDTO() {
    }
    
    public OrdenDTO(Long id, LocalDate fechaOrden, String nombre, String numeroOrden, Integer pacienteId) {
        this.id = id;
        this.fechaOrden = fechaOrden;
        this.nombre = nombre;
        this.numeroOrden = numeroOrden;
        this.pacienteId = pacienteId;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public LocalDate getFechaOrden() {
        return fechaOrden;
    }
    
    public void setFechaOrden(LocalDate fechaOrden) {
        this.fechaOrden = fechaOrden;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getNumeroOrden() {
        return numeroOrden;
    }
    
    public void setNumeroOrden(String numeroOrden) {
        this.numeroOrden = numeroOrden;
    }
    
    public Integer getPacienteId() {
        return pacienteId;
    }
    
    public void setPacienteId(Integer pacienteId) {
        this.pacienteId = pacienteId;
    }
    
    @Override
    public String toString() {
        return "OrdenDTO{" +
                "id=" + id +
                ", fechaOrden=" + fechaOrden +
                ", nombre='" + nombre + '\'' +
                ", numeroOrden='" + numeroOrden + '\'' +
                ", pacienteId=" + pacienteId +
                '}';
    }
}
