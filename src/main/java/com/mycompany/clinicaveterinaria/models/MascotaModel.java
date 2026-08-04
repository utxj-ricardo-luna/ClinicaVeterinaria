/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicaveterinaria.models;

import java.time.LocalDate;

/**
 *
 * @author DOCENTE-2
 */
public class MascotaModel {

    public int getIdtbl_mascota() {
        return idtbl_mascota;
    }

    public void setIdtbl_mascota(int idtbl_mascota) {
        this.idtbl_mascota = idtbl_mascota;
    }

    public int getIdtbl_cliente() {
        return idtbl_cliente;
    }

    public void setIdtbl_cliente(int idtbl_cliente) {
        this.idtbl_cliente = idtbl_cliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdtbl_especie() {
        return idtbl_especie;
    }

    public void setIdtbl_especie(int idtbl_especie) {
        this.idtbl_especie = idtbl_especie;
    }

    public int getIdtbl_raza() {
        return idtbl_raza;
    }

    public void setIdtbl_raza(int idtbl_raza) {
        this.idtbl_raza = idtbl_raza;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getChip() {
        return chip;
    }

    public void setChip(String chip) {
        this.chip = chip;
    }

    public boolean isEsterelizado() {
        return esterelizado;
    }

    public void setEsterelizado(boolean esterelizado) {
        this.esterelizado = esterelizado;
    }
    private int idtbl_mascota;
    private int idtbl_cliente;
    private String nombre;
    private int idtbl_especie;
    private int idtbl_raza;
    private LocalDate fecha_nacimiento;
    private char sexo;
    private String color;
    private String chip;
    private boolean esterelizado;
    
    public MascotaModel(){
        
    }
    public MascotaModel(int idtbl_cliente, String nombre, int idtbl_especie, int idtbl_raza, LocalDate fecha_nacimiento, char sexo,String color, String chip, boolean esterelizado ){
        this.idtbl_cliente = idtbl_cliente;
        this.nombre = nombre;
        this.idtbl_especie = idtbl_especie;
        this.idtbl_raza = idtbl_raza;
        this.fecha_nacimiento = fecha_nacimiento;
        this.sexo = sexo;
        this.color = color;
        this.chip = chip;
        this.esterelizado = esterelizado;
    }
    public MascotaModel(int idtbl_mascota,int idtbl_cliente, String nombre, int idtbl_especie, int idtbl_raza, LocalDate fecha_nacimiento, char sexo,String color, String chip, boolean esterelizado){
        this.idtbl_mascota = idtbl_mascota;
        this.idtbl_cliente = idtbl_cliente;
        this.nombre = nombre;
        this.idtbl_especie = idtbl_especie;
        this.idtbl_raza = idtbl_raza;
        this.fecha_nacimiento = fecha_nacimiento;
        this.sexo = sexo;
        this.color = color;
        this.chip = chip;
        this.esterelizado = esterelizado;
    }
}
