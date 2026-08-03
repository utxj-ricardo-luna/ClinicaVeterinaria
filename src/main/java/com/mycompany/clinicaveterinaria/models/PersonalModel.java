/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicaveterinaria.models;

/**
 *
 * @author DOCENTE-2
 */
public class PersonalModel {

    public int getIdtbl_personal() {
        return idtbl_personal;
    }

    public void setIdtbl_personal(int idtbl_personal) {
        this.idtbl_personal = idtbl_personal;
    }

    public String getTipo_personal() {
        return tipo_personal;
    }

    public void setTipo_personal(String tipo_personal) {
        this.tipo_personal = tipo_personal;
    }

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

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    private int idtbl_personal;
    private String tipo_personal;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String telefono;
    private String correo;
    private String usuario;
    private String contrasena;
    
    //Constructor vacio
    public PersonalModel(){
        
    }
    //Constructro todos los campos
    public PersonalModel(int idtbl_personal, String tipo_personal, String nombre, String apellidos, String direccion, String telefono, String correo, String usuario, String contrasena){
        this.idtbl_personal = idtbl_personal;
        this.tipo_personal = tipo_personal;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }
    //Constructor todos los campos menos el id
    public PersonalModel( String tipo_personal, String nombre, String apellidos, String direccion, String telefono, String correo, String usuario, String contrasena){
        this.tipo_personal = tipo_personal;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }
}
