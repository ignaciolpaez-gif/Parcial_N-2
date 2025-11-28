package com.veterinaria;

import com.veterinaria.DAO.Class.EmpleadoDAOImpl;
import com.veterinaria.DAO.DBInitializer;
import com.veterinaria.controller.LoginController;
import com.veterinaria.view.LoginView;

public class Main {

    public static void main(String[] args) {

        // Inicializar base de datos
        DBInitializer.inicializar();
        System.out.println("Sistema iniciado correctamente.");

        // Mostrar login
        LoginView login = new LoginView();
        new LoginController(login, new EmpleadoDAOImpl());
        login.setVisible(true);
    }
}
