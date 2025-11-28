package com.veterinaria.model;

import java.time.LocalDate;

public class Gato extends Mascota {

    public Gato(int id, String nombre, LocalDate fechaNacimiento, double peso) {
        super(id, nombre, fechaNacimiento, peso);
    }

    @Override
    public String getRecomendacionCuidado() {
        return "El gato necesita un ambiente tranquilo, rascadores y buena hidratación.";
    }
}