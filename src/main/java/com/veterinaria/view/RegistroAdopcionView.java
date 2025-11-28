package com.veterinaria.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegistroAdopcionView extends JFrame {

    private JTextField txtNombreAdoptante;
    private JTextField txtEdadAdoptante;
    private JTextField txtDireccionAdoptante;

    private JComboBox<String> cbEspecie;
    private JTextField txtNombreMascota;
    private JTextField txtPeso;
    private JTextField txtNacimiento;

    private JButton btnRegistrar;

    public RegistroAdopcionView() {

        setTitle("Registrar Adopción");
        setSize(350, 350);
        setLayout(new GridLayout(10, 2, 5, 5));
        setLocationRelativeTo(null);

        add(new JLabel("Nombre Adoptante:"));
        txtNombreAdoptante = new JTextField();
        add(txtNombreAdoptante);

        add(new JLabel("Edad Adoptante:"));
        txtEdadAdoptante = new JTextField();
        add(txtEdadAdoptante);

        add(new JLabel("Dirección:"));
        txtDireccionAdoptante = new JTextField();
        add(txtDireccionAdoptante);

        add(new JLabel("Especie Mascota:"));
        cbEspecie = new JComboBox<>(new String[]{"Perro", "Gato"});
        add(cbEspecie);

        add(new JLabel("Nombre Mascota:"));
        txtNombreMascota = new JTextField();
        add(txtNombreMascota);

        add(new JLabel("Peso Mascota:"));
        txtPeso = new JTextField();
        add(txtPeso);

        add(new JLabel("Fecha Nacimiento (AAAA-MM-DD):"));
        txtNacimiento = new JTextField();
        add(txtNacimiento);

        btnRegistrar = new JButton("Registrar Adopción");
        add(btnRegistrar);
    }

    public String getNombreAdoptante() { return txtNombreAdoptante.getText(); }

    public int getEdadAdoptante() { return Integer.parseInt(txtEdadAdoptante.getText()); }

    public String getDireccionAdoptante() { return txtDireccionAdoptante.getText(); }

    public String getEspecie() { return cbEspecie.getSelectedItem().toString(); }

    public String getNombreMascota() { return txtNombreMascota.getText(); }

    public double getPesoMascota() { return Double.parseDouble(txtPeso.getText()); }

    public String getNacimiento() { return txtNacimiento.getText(); }

    public void setRegistrarAction(ActionListener listener) { btnRegistrar.addActionListener(listener); }
}