package com.veterinaria.DAO.Class;

import com.veterinaria.model.Adoptante;
import com.veterinaria.DAO.ConexionH2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class AdoptanteDAOImpl implements AdoptanteDAO {

    @Override
    public int guardarAdoptante(Adoptante adoptante) {
        String sql = "INSERT INTO adoptante (nombre, edad, direccion) VALUES (?, ?, ?)";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, adoptante.getNombre());
            stmt.setInt(2, adoptante.getEdad());
            stmt.setString(3, adoptante.getDireccion());

            stmt.executeUpdate();

            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Adoptante obtenerPorId(int id) {
        String sql = "SELECT * FROM adoptante WHERE id = ?";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Adoptante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("edad"),
                        rs.getString("direccion")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}