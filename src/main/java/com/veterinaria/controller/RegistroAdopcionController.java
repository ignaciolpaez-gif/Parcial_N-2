package com.veterinaria.controller;

import com.veterinaria.DAO.Class.AdoptanteDAO;
import com.veterinaria.DAO.Class.AdopcionDAO;
import com.veterinaria.DAO.Class.MascotaDAO;
import com.veterinaria.model.*;
import com.veterinaria.view.RegistroAdopcionView;
import com.veterinaria.view.TicketView;

import javax.swing.*;
import java.time.LocalDate;

public class RegistroAdopcionController {

    private RegistroAdopcionView view;
    private AdoptanteDAO adoptanteDAO;
    private MascotaDAO mascotaDAO;
    private AdopcionDAO adopcionDAO;

    public RegistroAdopcionController(
            RegistroAdopcionView view,
            AdoptanteDAO adoptanteDAO,
            MascotaDAO mascotaDAO,
            AdopcionDAO adopcionDAO
    ) {
        this.view = view;
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
        this.adopcionDAO = adopcionDAO;

        view.setRegistrarAction(e -> registrar());
    }

    private void registrar() {
        try {
            // ADOPTANTE
            Adoptante adoptante = new Adoptante(
                    0,
                    view.getNombreAdoptante(),
                    view.getEdadAdoptante(),
                    view.getDireccionAdoptante()
            );
            int adoptanteID = adoptanteDAO.guardarAdoptante(adoptante);

            // MASCOTA
            Mascota mascota;
            if (view.getEspecie().equals("Perro")) {
                mascota = new Perro(0, view.getNombreMascota(),
                        LocalDate.parse(view.getNacimiento()),
                        view.getPesoMascota());
            } else {
                mascota = new Gato(0, view.getNombreMascota(),
                        LocalDate.parse(view.getNacimiento()),
                        view.getPesoMascota());
            }

            int mascotaID = mascotaDAO.guardarMascota(mascota);

            adoptante.setId(adoptanteID);
            mascota.setId(mascotaID);

            // EMPLEADO
            Empleado empleado = UsuarioLogueado.getInstancia().getEmpleado();

            // ADOPCIÓN
            Adopcion adopcion = new Adopcion(0, adoptante, mascota, empleado);
            adopcionDAO.guardarAdopcion(adopcion);

            // TICKET
            String ticket = "===== TICKET DE ADOPCIÓN =====\n" +
                    "Adoptante: " + adoptante.getNombre() + "\n" +
                    "Edad: " + adoptante.getEdad() + "\n" +
                    "Dirección: " + adoptante.getDireccion() + "\n\n" +
                    "Mascota: " + mascota.getNombre() + "\n" +
                    "Especie: " + mascota.getClass().getSimpleName() + "\n" +
                    "Peso: " + mascota.getPeso() + "\n" +
                    "Nacimiento: " + mascota.getFechaNacimiento() + "\n\n" +
                    "Cuidado recomendado:\n" +
                    mascota.getRecomendacionCuidado() + "\n\n" +
                    "Empleado responsable: " + empleado.getNombre();

            TicketView ticketView = new TicketView(ticket);
            ticketView.setVisible(true);

            JOptionPane.showMessageDialog(view, "Adopción registrada con éxito.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view,
                    "Error al registrar adopción: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
