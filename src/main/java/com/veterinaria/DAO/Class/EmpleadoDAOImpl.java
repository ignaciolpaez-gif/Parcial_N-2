package com.veterinaria.DAO.Class;

import com.veterinaria.DAO.ConexionH2;
import com.veterinaria.model.Empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmpleadoDAOImpl implements EmpleadoDAO {

    @Override
    public Empleado buscarPorUsername(String username) {
        String sql = "SELECT * FROM empleado WHERE username = ?";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Empleado(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean registrarEmpleado(Empleado empleado) {

        // 1. Verificar si ya existe el username
        if (buscarPorUsername(empleado.getUsername()) != null) {
            System.out.println("El usuario ya existe.");
            return false;
        }

        String sql = "INSERT INTO empleado (nombre, username, password) VALUES (?, ?, ?)";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getUsername());
            stmt.setString(3, empleado.getPassword());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}