package com.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class MensajeRequest {
    
    @NotBlank(message = "El mensaje no puede estar vacío")
    @Size(min = 1, max = 500, message = "El mensaje debe tener entre 1 y 500 caracteres")
    private String mensaje;
    
    private String prefijo;
    private String sufijo;

    // Constructores
    public MensajeRequest() {}

    public MensajeRequest(String mensaje) {
        this.mensaje = mensaje;
    }

    public MensajeRequest(String mensaje, String prefijo, String sufijo) {
        this.mensaje = mensaje;
        this.prefijo = prefijo;
        this.sufijo = sufijo;
    }

    // Getters y Setters
    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getPrefijo() {
        return prefijo;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    public String getSufijo() {
        return sufijo;
    }

    public void setSufijo(String sufijo) {
        this.sufijo = sufijo;
    }

    @Override
    public String toString() {
        return "MensajeRequest{" +
                "mensaje='" + mensaje + '\'' +
                ", prefijo='" + prefijo + '\'' +
                ", sufijo='" + sufijo + '\'' +
                '}';
    }
}
