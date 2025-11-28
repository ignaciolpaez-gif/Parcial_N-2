package com.veterinaria.DAO;

import java.sql.Connection;
import java.sql.Statement;

public class DBInitializer {

    public static void inicializar() {

        String empleadoSQL = """
            CREATE TABLE IF NOT EXISTS empleado (
                id IDENTITY PRIMARY KEY,
                nombre VARCHAR(255) NOT NULL,
                username VARCHAR(255) NOT NULL UNIQUE,
                password VARCHAR(255) NOT NULL
            );
        """;

        String adoptanteSQL = """
            CREATE TABLE IF NOT EXISTS adoptante (
                id IDENTITY PRIMARY KEY,
                nombre VARCHAR(255),
                edad INT,
                direccion VARCHAR(255)
            );
        """;

        String mascotaSQL = """
            CREATE TABLE IF NOT EXISTS mascota (
                id IDENTITY PRIMARY KEY,
                nombre VARCHAR(255),
                fechaNacimiento DATE,
                peso DOUBLE,
                especie VARCHAR(50)  -- 'Perro' o 'Gato'
            );
        """;

        String adopcionSQL = """
            CREATE TABLE IF NOT EXISTS adopcion (
                id IDENTITY PRIMARY KEY,
                adoptante_id INT,
                mascota_id INT,
                empleado_id INT,
                FOREIGN KEY (adoptante_id) REFERENCES adoptante(id),
                FOREIGN KEY (mascota_id) REFERENCES mascota(id),
                FOREIGN KEY (empleado_id) REFERENCES empleado(id)
            );
        """;

        try (Connection conn = ConexionH2.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(empleadoSQL);
            stmt.execute(adoptanteSQL);
            stmt.execute(mascotaSQL);
            stmt.execute(adopcionSQL);

            System.out.println("Tablas creadas correctamente.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}