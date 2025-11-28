package com.veterinaria.DAO.Class;

import com.veterinaria.model.Adopcion;

public interface AdopcionDAO {

    boolean guardarAdopcion(Adopcion adopcion);

    Adopcion obtenerPorId(int id);
}