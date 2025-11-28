package com.veterinaria.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegistro;

    public LoginView() {
        setTitle("Login - Veterinaria");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Usuario:"));
        txtUsername = new JTextField();
        add(txtUsername);

        add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnLogin = new JButton("Iniciar Sesión");
        add(btnLogin);

        btnRegistro = new JButton("Registrarse");
        add(btnRegistro);
    }

    public String getUsername() { return txtUsername.getText(); }

    public String getPassword() { return new String(txtPassword.getPassword()); }

    public void setLoginAction(ActionListener listener) { btnLogin.addActionListener(listener); }

    public void setRegistroAction(ActionListener listener) { btnRegistro.addActionListener(listener); }

    public void cerrar() { dispose(); }
}