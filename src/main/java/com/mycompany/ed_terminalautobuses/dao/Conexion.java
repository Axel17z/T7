/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ed_terminalautobuses.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/terminaldb";
    private static final String USER = "root";
    private static final String PASSWORD = "guaymas";

    private static Connection conn;

    public static Connection getConnection() {
        if (conn == null) {
            try {
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conectado a MySQL correctamente");
            } catch (SQLException e) {
                System.out.println("Error en la conexión: " + e.getMessage());
            }
        }
        return conn;
    }
}
