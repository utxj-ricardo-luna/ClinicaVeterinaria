/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicaveterinaria.controller;

import com.mycompany.clinicaveterinaria.conexion.ConexionDB;
import com.mycompany.clinicaveterinaria.models.ClienteModel;
import com.mycompany.clinicaveterinaria.models.PersonalModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DOCENTE-2
 */
public class ControllerClientes {
    public static boolean insertarClientes(ClienteModel cliente){
        String sql = "INSERT INTO tbl_cliente (nombre, apellidos, "
                + "direccion, telefono, correo) VALUES (?,?,?,?,?)";
        try(Connection cn = ConexionDB.obtenerConexion(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getDireccion());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCorreo());
            
            ps.executeUpdate();
            return true;
            
        }catch (SQLException ex){
            ex.printStackTrace();
            return false;
        }
    }
    
    public static List<ClienteModel> obtenerCliete(){
        var lista = new ArrayList<ClienteModel>();
        String sql = "SELECT * FROM tbl_cliente";
        try(Connection cn = ConexionDB.obtenerConexion(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                lista.add(new ClienteModel(rs.getInt("idtbl_cliente"),rs.getString("nombre"),rs.getString("apellidos"),rs.getString("direccion"),rs.getString("telefono"
                                + ""),rs.getString("correo")));        
            }
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return lista;
    }
    
    public static boolean eliminarCliente(int idtbl_cliente){
        String sql = "DELETE FROM tbl_cliente WHERE idtbl_cliente = ?";
        try(Connection cn = ConexionDB.obtenerConexion(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setInt(1, idtbl_cliente);
            ps.executeUpdate();
            return true;
        }catch(SQLException ex){
            ex.printStackTrace();
            return false;
        }
    }
    
    public static boolean actualizarCliente(ClienteModel cliente){
        String sql = "UPDATE tbl_cliente SET nombre=?,apellidos=?, direccion=?, telefono=?"
                + ",correo=?WHERE idtbl_cliente=?";
        try(Connection cn = ConexionDB.obtenerConexion(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setInt(1, cliente.getIdtbl_cliente());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellidos());
            ps.setString(4, cliente.getDireccion());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getCorreo());
            
            ps.executeUpdate();
            return true;
        }catch(SQLException ex){
            ex.printStackTrace();
            return false;
        }
    }
}
