/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ed_terminalautobuses.controller;

import com.mycompany.ed_terminalautobuses.dao.PasajeroDAO;
import com.mycompany.ed_terminalautobuses.modelos.Pasajero;
import java.util.ArrayList;

public class PasajeroController {

    private PasajeroDAO dao;

    public PasajeroController() {
        dao = new PasajeroDAO();
    }

    public boolean agregarPasajero(String nombre, String telefono) {
        Pasajero p = new Pasajero(nombre, telefono);
        return dao.create(p);
    }

    public ArrayList<Pasajero> obtenerPasajeros() {
        return dao.readAll();
    }

    public boolean actualizarPasajero(int id, String nombre, String telefono) {
        Pasajero p = new Pasajero(id, nombre, telefono);
        return dao.update(p);
    }

    public boolean eliminarPasajero(int id) {
        return dao.delete(id);
    }
}