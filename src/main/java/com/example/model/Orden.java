package com.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "orden")
public class Orden {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fecha_orden")
    private LocalDate fechaOrden;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "nombre", nullable = false)
    private String nombre;
    
    @Column(name = "numero_orden")
    private String numeroOrden;
    
    @Column(name = "paciente_id")
    private Integer pacienteId;
    
    // Constructores
    public Orden() {
    }
    
    public Orden(LocalDate fechaOrden, String nombre, String numeroOrden, Integer pacienteId) {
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
        return "Orden{" +
                "id=" + id +
                ", fechaOrden=" + fechaOrden +
                ", nombre='" + nombre + '\'' +
                ", numeroOrden='" + numeroOrden + '\'' +
                ", pacienteId=" + pacienteId +
                '}';
    }
}
