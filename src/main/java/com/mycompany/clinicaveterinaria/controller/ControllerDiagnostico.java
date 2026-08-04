/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicaveterinaria.controller;

import com.mycompany.clinicaveterinaria.conexion.ConexionDB;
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
public class ControllerDiagnostico {
    public static boolean insertarPersonal(PersonalModel personal){
        String sql = "INSERT INTO tbl_personal (tipo_personal, nombre, apellidos, "
                + "direccion, telefono, correo, usuario, contrasena) VALUES (?,?,?,?,?,?,?,?)";
        try(Connection cn = ConexionDB.obtenerConexion(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setString(1, personal.getTipo_personal());
            ps.setString(2, personal.getNombre());
            ps.setString(3, personal.getApellidos());
            ps.setString(4, personal.getDireccion());
            ps.setString(5, personal.getTelefono());
            ps.setString(6, personal.getCorreo());
            ps.setString(7, personal.getUsuario());
            ps.setString(8, personal.getContrasena());
            
            ps.executeUpdate();
            return true;
            
        }catch (SQLException ex){
            ex.printStackTrace();
            return false;
        }
    }
    
    public static List<PersonalModel> obtenerPersonal(){
        var lista = new ArrayList<PersonalModel>();
        String sql = "SELECT * FROM tbl_personal";
        try(Connection cn = ConexionDB.obtenerConexion(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                lista.add(new PersonalModel(rs.getInt("idtbl_personal"),rs.getString("tipo_personal"),rs.getString("nombre"
                        + ""),rs.getString("apellidos"),rs.getString("direccion"),rs.getString("telefono"
                                + ""),rs.getString("correo"),rs.getString("usuario"),rs.getString("contrasena")));        
            }
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return lista;
    }
    
    public static boolean eliminarPersonal(int idtbl_personal){
        String sql = "DELETE FROM tbl_personal WHERE idtbl_personal = ?";
        try(Connection cn = ConexionDB.obtenerConexion(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setInt(1, idtbl_personal);
            ps.executeUpdate();
            return true;
        }catch(SQLException ex){
            ex.printStackTrace();
            return false;
        }
    }
    
    public static boolean actuaizarPersonal(PersonalModel personal){
        String sql = "UPDATE tbl_personal SET tipo_personal=?,nombre=?,apellidos=?, direccion=?, telefono=?"
                + ",correo=?,usuario=?,contrasena=? WHERE idtbl_personal=?";
        try(Connection cn = ConexionDB.obtenerConexion(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setString(1, personal.getTipo_personal());
            ps.setString(2, personal.getNombre());
            ps.setString(3, personal.getApellidos());
            ps.setString(4, personal.getDireccion());
            ps.setString(5, personal.getTelefono());
            ps.setString(6, personal.getCorreo());
            ps.setString(7, personal.getUsuario());
            ps.setString(8, personal.getContrasena());
            ps.setInt(9, personal.getIdtbl_personal());
            
            ps.executeUpdate();
            return true;
        }catch(SQLException ex){
            ex.printStackTrace();
            return false;
        }
    }
    
    public static boolean verificarCredenciales(String usuario, String contrasena){
        String sql = "SELECT * FROM tbl_personal WHERE usuario=? and constrasena=?";
        try(Connection cn = ConexionDB.obtenerConexion(); PreparedStatement ps = cn.prepareCall(sql) ){
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            try(ResultSet rs = ps.executeQuery()){
                return rs.next();
            }
        }catch(SQLException ex){
            ex.printStackTrace();
            return false;
        }
    } 
}
