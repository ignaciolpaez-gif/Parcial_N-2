package com.veterinaria.DAO.Class;

import com.veterinaria.model.Adoptante;

public interface AdoptanteDAO {

    int guardarAdoptante(Adoptante adoptante);

    Adoptante obtenerPorId(int id);
}