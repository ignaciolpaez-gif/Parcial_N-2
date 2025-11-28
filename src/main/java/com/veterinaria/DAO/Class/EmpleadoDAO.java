package com.veterinaria.DAO.Class;

import com.veterinaria.model.Empleado;

public interface EmpleadoDAO {

    Empleado buscarPorUsername(String username);

    boolean registrarEmpleado(Empleado empleado);
}