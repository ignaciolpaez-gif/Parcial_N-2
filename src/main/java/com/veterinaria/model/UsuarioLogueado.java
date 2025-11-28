package com.veterinaria.model;

public class UsuarioLogueado {

    private static UsuarioLogueado instancia;
    private Empleado empleado;

    private UsuarioLogueado() {}

    public static UsuarioLogueado getInstancia() {
        if (instancia == null) {
            instancia = new UsuarioLogueado();
        }
        return instancia;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
}