package com.veterinaria.controller;

import com.veterinaria.DAO.Class.EmpleadoDAO;
import com.veterinaria.model.Empleado;
import com.veterinaria.model.UsuarioLogueado;
import com.veterinaria.view.LoginView;
import com.veterinaria.view.MenuPrincipalView;
import com.veterinaria.view.RegistroView;

import javax.swing.*;

public class LoginController {

    private LoginView view;
    private EmpleadoDAO empleadoDAO;

    public LoginController(LoginView view, EmpleadoDAO empleadoDAO) {
        this.view = view;
        this.empleadoDAO = empleadoDAO;

        view.setLoginAction(e -> intentarLogin());
        view.setRegistroAction(e -> abrirRegistro());
    }

    private void intentarLogin() {
        String username = view.getUsername();
        String password = view.getPassword();

        Empleado empleado = empleadoDAO.buscarPorUsername(username);

        if (empleado == null) {
            JOptionPane.showMessageDialog(view,
                    "El usuario no existe. Por favor regístrate.",
                    "Aviso",
                    JOptionPane.INFORMATION_MESSAGE);
            abrirRegistro();
            return;
        }

        if (!empleado.getPassword().equals(password)) {
            JOptionPane.showMessageDialog(view,
                    "Contraseña incorrecta.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        UsuarioLogueado.getInstancia().setEmpleado(empleado);

        view.cerrar();

        MenuPrincipalView menu = new MenuPrincipalView(empleado.getNombre());
        new MenuPrincipalController(menu);
        menu.setVisible(true);
    }

    private void abrirRegistro() {
        RegistroView registroView = new RegistroView();
        new RegistroController(registroView, empleadoDAO);
        registroView.setVisible(true);
    }
}