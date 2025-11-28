package com.veterinaria.model;

public class Adopcion {
    private int id;
    private Adoptante adoptante;
    private Mascota mascota;
    private Empleado empleado;

    public Adopcion() {}

    public Adopcion(int id, Adoptante adoptante, Mascota mascota, Empleado empleado) {
        this.id = id;
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.empleado = empleado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Adoptante getAdoptante() { return adoptante; }
    public void setAdoptante(Adoptante adoptante) { this.adoptante = adoptante; }

    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }

    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
}