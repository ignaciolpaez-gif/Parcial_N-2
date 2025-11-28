package com.veterinaria.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MenuPrincipalView extends JFrame {

    private JButton btnRegistrarAdopcion;
    private JButton btnSalir;

    public MenuPrincipalView(String empleadoNombre) {

        setTitle("Menú Principal - Bienvenido " + empleadoNombre);
        setSize(300, 200);
        setLayout(new GridLayout(2, 1, 10, 10));
        setLocationRelativeTo(null);

        btnRegistrarAdopcion = new JButton("Registrar Adopción");
        btnSalir = new JButton("Cerrar Sesión");

        add(btnRegistrarAdopcion);
        add(btnSalir);
    }

    public void setRegistrarAdopcionAction(ActionListener listener) { btnRegistrarAdopcion.addActionListener(listener); }

    public void setSalirAction(ActionListener listener) { btnSalir.addActionListener(listener); }
}