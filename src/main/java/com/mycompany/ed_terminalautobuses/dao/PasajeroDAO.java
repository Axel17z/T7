/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ed_terminalautobuses.dao;

import com.mycompany.ed_terminalautobuses.modelos.Pasajero;
import java.sql.*;
import java.util.ArrayList;

public class PasajeroDAO {

    private Connection con;

    public PasajeroDAO() {
        con = Conexion.getConnection();
    }

   
    public boolean create(Pasajero p) {
        String sql = "INSERT INTO pasajero(nombre, telefono) VALUES (?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTelefono());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error CREATE: " + e.getMessage());
            return false;
        }
    }


    public ArrayList<Pasajero> readAll() {
        ArrayList<Pasajero> lista = new ArrayList<>();
        String sql = "SELECT * FROM pasajero";

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Pasajero p = new Pasajero(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("telefono")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error READ: " + e.getMessage());
        }
        return lista;
    }

 
    public boolean update(Pasajero p) {
        String sql = "UPDATE pasajero SET nombre=?, telefono=? WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTelefono());
            ps.setInt(3, p.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error UPDATE: " + e.getMessage());
            return false;
        }
    }


    public boolean delete(int id) {
        String sql = "DELETE FROM pasajero WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error DELETE: " + e.getMessage());
            return false;
        }
    }
}