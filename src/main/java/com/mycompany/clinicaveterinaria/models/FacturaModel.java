/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicaveterinaria.models;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author DOCENTE-2
 */
public class FacturaModel {

    public int getIdtbl_diagnostico() {
        return idtbl_diagnostico;
    }

    public void setIdtbl_diagnostico(int idtbl_diagnostico) {
        this.idtbl_diagnostico = idtbl_diagnostico;
    }

    public int getIdtbl_mascota() {
        return idtbl_mascota;
    }

    public void setIdtbl_mascota(int idtbl_mascota) {
        this.idtbl_mascota = idtbl_mascota;
    }

    public int getIdtbl_personal() {
        return idtbl_personal;
    }

    public void setIdtbl_personal(int idtbl_personal) {
        this.idtbl_personal = idtbl_personal;
    }

    public String getTipo_diagnostico() {
        return tipo_diagnostico;
    }

    public void setTipo_diagnostico(String tipo_diagnostico) {
        this.tipo_diagnostico = tipo_diagnostico;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getDiagnostico_medico() {
        return diagnostico_medico;
    }

    public void setDiagnostico_medico(String diagnostico_medico) {
        this.diagnostico_medico = diagnostico_medico;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(String gravedad) {
        this.gravedad = gravedad;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getEstado_tratamiento() {
        return estado_tratamiento;
    }

    public void setEstado_tratamiento(String estado_tratamiento) {
        this.estado_tratamiento = estado_tratamiento;
    }
    private int idtbl_diagnostico;
    private int idtbl_mascota;
    private int idtbl_personal;
    private String tipo_diagnostico;
    private String sintomas;
    private double temperatura;
    private double peso;
    private String diagnostico_medico;
    private String gravedad;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado_tratamiento;
    
}
