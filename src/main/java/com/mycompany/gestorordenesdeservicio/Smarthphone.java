/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorordenesdeservicio;

/**
 *
 * @author jerar
 */
package modelo;

public class Smartphone extends EquipoReparacion {
    private String sistemaOperativo;
    private boolean cambioPantalla;

    public Smartphone(String cliente, String falla, Urgencia urgencia, int horas,
                      boolean respaldo, boolean limpieza, String so, boolean pantalla) {
        super(cliente, falla, urgencia, horas, respaldo, limpieza);
        setSistemaOperativo(so);
        this.cambioPantalla = pantalla;
    }

    public void setSistemaOperativo(String so) {
        if (so == null || !(so.equalsIgnoreCase("Android") || so.equalsIgnoreCase("iOS")))
            throw new IllegalArgumentException("El sistema operativo debe ser Android o iOS.");
        this.sistemaOperativo = so;
    }

    @Override
    public double calcularPresupuesto() {
        double subtotal = getHorasManoObra() * 250.00 + (cambioPantalla ? 1800.00 : 0);
        return aplicarServiciosYUrgencia(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        return "Smartphone " + sistemaOperativo + (cambioPantalla ? " | Cambio de pantalla" : "");
    }
}