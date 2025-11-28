package com.amilcarsystems.hashpasient.entity;

public class Patient {
    private String expediente;
    private String nombre;
    private int edad;

    public Patient(String expediente, String nombre, int edad) {
        this.expediente = expediente;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getExpediente() { return expediente; }

    @Override
    public String toString() {
        return expediente + " | " + nombre + " | Edad: " + edad;
    }

}
