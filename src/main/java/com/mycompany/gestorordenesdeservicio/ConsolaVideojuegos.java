/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorordenesdeservicio;

/**
 *
 * @author jerar
 */

public class ConsolaVideojuegos  extends EquipoReparacion {
    
     private int cantidadControles;

    public ConsolaVideojuegos(String cliente, String falla, Urgencia urgencia, int horas,
                              boolean respaldo, boolean limpieza, int controles) {
        super(cliente, falla, urgencia, horas, respaldo, limpieza);
        setCantidadControles(controles);
    } 

    public int getCantidadControles(){
        return cantidadControles;
    }

    public void setCantidadControles(int cantidadControles){
        if (cantidadControles < 0 || cantidadControles > 4)
            throw new IllegalArgumentException("La cantidad de controles debe estar entre 0 y 4.");
        this.cantidadControles = cantidadControles;
    }
    
    @Override
    public double calcularPresupuesto(){
        double subtotal = getHorasManoObra() * 300.00 + cantidadControles * 150.00;
        return aplicarServiciosYUrgencia(subtotal);
    }
    
    @Override   
    public String getEspecificationTecnical(){
        return"Consola de Videojuegos || Controles revisados: " + cantidadControles;
    }

}
