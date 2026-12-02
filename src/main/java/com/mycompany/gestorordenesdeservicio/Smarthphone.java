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

public class Smarthphone extends EquipoReparacion {
    private String sistemaOperativo;
    private boolean cambioPantalla;

    public Smarthphone(String cliente, String falla, String urgencia, int horas,
                      boolean respaldoDatos, boolean limpiezaInterna, String sistemaOperativo, boolean cambioPantalla) {
        
        super(cliente, falla, urgencia, horas, respaldoDatos, limpiezaInterna);
        
        
        setSistemaOperativo(sistemaOperativo);
        
        this.cambioPantalla = cambioPantalla;
    }

    public void setSistemaOperativo(String so) {
        if (so == null || !(so.equalsIgnoreCase("Android") || so.equalsIgnoreCase("iOS")))
            throw new IllegalArgumentException("El sistema operativo debe ser Android o iOS.");
        this.sistemaOperativo = so;
    }

    @Override
    public double calcularPresupuesto() {
        
        double subtotal = getHorasManoObra() * 250.00 + (cambioPantalla ? 1800.00 : 0);
        return aplicarServiciosYUrgencias(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        return "Smartphone " + sistemaOperativo + (cambioPantalla ?" |Cambio de pantalla" : "");
    }
}