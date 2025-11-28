package com.veterinaria.model;

import java.time.LocalDate;

public abstract class Mascota {
    private int id;
    private String nombre;
    private LocalDate fechaNacimiento;
    private double peso;

    public Mascota() {}

    public Mascota(int id, String nombre, LocalDate fechaNacimiento, double peso) {
        this.id = id;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    public abstract String getRecomendacionCuidado();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
}