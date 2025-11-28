package com.veterinaria.view;

import javax.swing.*;
import java.awt.*;

public class TicketView extends JFrame {

    public TicketView(String contenido) {
        setTitle("Ticket de Adopción");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea(contenido);
        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}
