package com.dashboard.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:mysql://localhost:3306/dashboard_desempeno?useSSL=false&serverTimezone=UTC"
    );

    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection conectar() {

        Connection conexion = null;

        try {
            if (USER == null || PASSWORD == null) {
                throw new SQLException(
                        "Faltan las variables de entorno DB_USER o DB_PASSWORD"
                );
            }

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Conexion exitosa con MySQL");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar con MySQL:");
            e.printStackTrace();
        }

        return conexion;
    }
}
