package com.example.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

public class OrdenAtencion {

        private int numero_orden;

        public int getNumero_orden() {
            return numero_orden;
        }

        public void setNumero_orden(int numero_orden) {
            this.numero_orden = numero_orden;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public LocalDateTime getFecha_orden() {
            return fecha_orden;
        }

        public void setFecha_orden(LocalDateTime fecha_orden) {
            this.fecha_orden = fecha_orden;
        }

        public String getRut() {
            return rut;
        }

        public void setRut(String rut) {
            this.rut = rut;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public LocalDateTime getFecha_nacimiento() {
            return fecha_nacimiento;
        }

        public void setFecha_nacimiento(LocalDateTime fecha_nacimiento) {
            this.fecha_nacimiento = fecha_nacimiento;
        }

        private String nombre;

        private LocalDateTime fecha_orden;

        private String rut;

        private String email;

        private LocalDateTime fecha_nacimiento;


    public int getEdad() {
        if (fecha_nacimiento == null) {
            return 0; // o lanzar IllegalStateException
        }

        LocalDate fechaNacimiento = fecha_nacimiento.toLocalDate();
        LocalDate hoy = LocalDate.now();

        return Period.between(fechaNacimiento, hoy).getYears();
    }



    }

