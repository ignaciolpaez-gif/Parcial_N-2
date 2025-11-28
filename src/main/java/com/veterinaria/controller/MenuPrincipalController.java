package com.veterinaria.controller;

import com.veterinaria.DAO.Class.EmpleadoDAOImpl;
import com.veterinaria.model.UsuarioLogueado;
import com.veterinaria.view.LoginView;
import com.veterinaria.view.MenuPrincipalView;
import com.veterinaria.view.RegistroAdopcionView;
import com.veterinaria.DAO.Class.AdopcionDAOImpl;
import com.veterinaria.DAO.Class.MascotaDAOImpl;
import com.veterinaria.DAO.Class.AdoptanteDAOImpl;


public class MenuPrincipalController {

    private MenuPrincipalView view;

    public MenuPrincipalController(MenuPrincipalView view) {
        this.view = view;

        view.setRegistrarAdopcionAction(e -> abrirAdopcion());
        view.setSalirAction(e -> cerrarSesion());
    }

    private void abrirAdopcion() {
        RegistroAdopcionView adopcionView = new RegistroAdopcionView();
        new RegistroAdopcionController(
                adopcionView,
                new AdoptanteDAOImpl(),
                new MascotaDAOImpl(),
                new AdopcionDAOImpl(
                        new AdoptanteDAOImpl(),
                        new MascotaDAOImpl(),
                        new EmpleadoDAOImpl()
                )
        );
        adopcionView.setVisible(true);
    }

    private void cerrarSesion() {
        UsuarioLogueado.getInstancia().setEmpleado(null);
        view.dispose();

        LoginView login = new LoginView();
        new LoginController(login, new EmpleadoDAOImpl());
        login.setVisible(true);
    }
}