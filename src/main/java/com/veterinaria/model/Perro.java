package com.veterinaria.model;

import java.time.LocalDate;

public class Perro extends Mascota {

    public Perro(int id, String nombre, LocalDate fechaNacimiento, double peso) {
        super(id, nombre, fechaNacimiento, peso);
    }

    @Override
    public String getRecomendacionCuidado() {
        return "El perro necesita paseos diarios, agua fresca y una dieta balanceada.";
    }
}