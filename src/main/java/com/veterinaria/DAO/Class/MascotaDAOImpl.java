package com.veterinaria.DAO.Class;

import com.veterinaria.model.Gato;
import com.veterinaria.model.Mascota;
import com.veterinaria.model.Perro;
import com.veterinaria.DAO.ConexionH2;

import java.sql.*;

public class MascotaDAOImpl implements MascotaDAO {

    @Override
    public int guardarMascota(Mascota mascota) {
        String sql = "INSERT INTO mascota (nombre, fechaNacimiento, peso, especie) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, mascota.getNombre());
            stmt.setDate(2, Date.valueOf(mascota.getFechaNacimiento()));
            stmt.setDouble(3, mascota.getPeso());
            stmt.setString(4, mascota instanceof Perro ? "Perro" : "Gato");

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
    public Mascota obtenerPorId(int id) {
        String sql = "SELECT * FROM mascota WHERE id = ?";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String especie = rs.getString("especie");

                if (especie.equals("Perro")) {
                    return new Perro(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDate("fechaNacimiento").toLocalDate(),
                            rs.getDouble("peso")
                    );
                } else {
                    return new Gato(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDate("fechaNacimiento").toLocalDate(),
                            rs.getDouble("peso")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}