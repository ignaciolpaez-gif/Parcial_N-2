package com.veterinaria.DAO.Class;

import com.veterinaria.model.Adopcion;
import com.veterinaria.DAO.ConexionH2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdopcionDAOImpl implements AdopcionDAO {

    private AdoptanteDAO adoptanteDAO;
    private MascotaDAO mascotaDAO;
    private EmpleadoDAO empleadoDAO;

    public AdopcionDAOImpl(AdoptanteDAO adoptanteDAO, MascotaDAO mascotaDAO, EmpleadoDAO empleadoDAO) {
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
        this.empleadoDAO = empleadoDAO;
    }

    @Override
    public boolean guardarAdopcion(Adopcion adopcion) {

        String sql = "INSERT INTO adopcion (adoptante_id, mascota_id, empleado_id) VALUES (?, ?, ?)";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, adopcion.getAdoptante().getId());
            stmt.setInt(2, adopcion.getMascota().getId());
            stmt.setInt(3, adopcion.getEmpleado().getId());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Adopcion obtenerPorId(int id) {

        String sql = "SELECT * FROM adopcion WHERE id = ?";

        try (Connection conn = ConexionH2.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Adopcion(
                        rs.getInt("id"),
                        adoptanteDAO.obtenerPorId(rs.getInt("adoptante_id")),
                        mascotaDAO.obtenerPorId(rs.getInt("mascota_id")),
                        empleadoDAO.buscarPorUsername(
                                // no tenemos ID → buscamos username por otro DAO
                                null
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}