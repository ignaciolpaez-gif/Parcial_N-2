package com.veterinaria.DAO.Class;

import com.veterinaria.model.Mascota;

public interface MascotaDAO {

    int guardarMascota(Mascota mascota);

    Mascota obtenerPorId(int id);
}