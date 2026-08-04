/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicaveterinaria.models;

/**
 *
 * @author DOCENTE-2
 */
public class ClienteModel {

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getIdtbl_cliente() {
        return idtbl_cliente;
    }

    public void setIdtbl_cliente(int idtbl_cliente) {
        this.idtbl_cliente = idtbl_cliente;
    }
    private int idtbl_cliente;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String telefono;
    private String correo;
    
    public ClienteModel(){
        
    }
    public ClienteModel(String nombre, String apellidos, String direccion, String telefono, String correo){
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }
    public ClienteModel(int idtbl_cliente,String nombre, String apellidos, String direccion, String telefono, String correo){
        this.idtbl_cliente = idtbl_cliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }
    
}
