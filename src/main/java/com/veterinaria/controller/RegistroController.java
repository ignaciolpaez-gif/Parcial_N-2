package com.veterinaria.controller;

import com.veterinaria.DAO.Class.EmpleadoDAO;
import com.veterinaria.model.Empleado;
import com.veterinaria.view.RegistroView;

import javax.swing.*;

public class RegistroController {

    private RegistroView view;
    private EmpleadoDAO empleadoDAO;

    public RegistroController(RegistroView view, EmpleadoDAO empleadoDAO) {
        this.view = view;
        this.empleadoDAO = empleadoDAO;

        view.setRegistrarAction(e -> registrar());
    }

    private void registrar() {
        String nombre = view.getNombre();
        String username = view.getUsername();
        String password = view.getPassword();

        if (nombre.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "Todos los campos son obligatorios.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Empleado empleado = new Empleado(0, nombre, username, password);

        boolean ok = empleadoDAO.registrarEmpleado(empleado);

        if (ok) {
            JOptionPane.showMessageDialog(view,
                    "Registro exitoso. Ahora puedes iniciar sesión.");
            view.cerrar();
        } else {
            JOptionPane.showMessageDialog(view,
                    "Error registrando empleado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}