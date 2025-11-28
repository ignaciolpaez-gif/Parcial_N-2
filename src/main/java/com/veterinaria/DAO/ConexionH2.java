package com.veterinaria.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionH2 {

    private static final String URL = "jdbc:h2:./database/veterinariaDB;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private static ConexionH2 instance;

    private ConexionH2() { }

    public static ConexionH2 getInstance() {
        if (instance == null) {
            instance = new ConexionH2();
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            // SIEMPRE crear una conexión nueva
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
