package com.example.dto;

import java.time.LocalDateTime;

public class MensajeResponse {
    
    private String resultado;
    private int longitud;
    private LocalDateTime timestamp;
    private String status;

    // Constructores
    public MensajeResponse() {
        this.timestamp = LocalDateTime.now();
        this.status = "success";
    }

    public MensajeResponse(String resultado) {
        this.resultado = resultado;
        this.longitud = resultado != null ? resultado.length() : 0;
        this.timestamp = LocalDateTime.now();
        this.status = "success";
    }

    public MensajeResponse(String resultado, String status) {
        this.resultado = resultado;
        this.longitud = resultado != null ? resultado.length() : 0;
        this.timestamp = LocalDateTime.now();
        this.status = status;
    }

    // Getters y Setters
    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
        this.longitud = resultado != null ? resultado.length() : 0;
    }

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MensajeResponse{" +
                "resultado='" + resultado + '\'' +
                ", longitud=" + longitud +
                ", timestamp=" + timestamp +
                ", status='" + status + '\'' +
                '}';
    }
}
