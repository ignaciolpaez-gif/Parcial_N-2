package com.veterinaria.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegistroView extends JFrame {

    private JTextField txtNombre;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnRegistrar;

    public RegistroView() {
        setTitle("Registro de Empleado");
        setSize(350, 250);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);

        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Usuario:"));
        txtUsername = new JTextField();
        add(txtUsername);

        add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnRegistrar = new JButton("Registrar");
        add(btnRegistrar);
    }

    public String getNombre() { return txtNombre.getText(); }

    public String getUsername() { return txtUsername.getText(); }

    public String getPassword() { return new String(txtPassword.getPassword()); }

    public void setRegistrarAction(ActionListener listener) { btnRegistrar.addActionListener(listener); }

    public void cerrar() { dispose(); }
}