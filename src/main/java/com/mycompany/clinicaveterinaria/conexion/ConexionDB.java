/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicaveterinaria.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author DOCENTE-2
 */
public class ConexionDB {
    private static final String URL="jdbc:mysql://localhost:3308/db_veterinaria";
    private static final String USER="root";
    private static final String PASS="1234";
    
    public static Connection obtenerConexion() throws SQLException{
        return DriverManager.getConnection(URL,USER,PASS);
    }
}
