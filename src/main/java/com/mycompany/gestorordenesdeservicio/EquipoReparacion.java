/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorordenesdeservicio;

/**
 *
 * @author aleja
 */
public abstract class EquipoReparacion {
    
    private String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private String estado;
    private String urgencia;
    private int horasManoObra;
    private boolean respaloDatos;
    private boolean limpiezaInterna;
    
    
    private static int contadorOrden = 101;
    
    public EquipoReparacion(String nombreCliente, String fallaReportada,String urgencia, 
            int horasManoObra, boolean respaldoDatos, boolean limpiezainterna){
        
        this.codigoOrden = "ORD-" + contadorOrden;
        contadorOrden++;
        
        this.estado = "Recibido";
        
        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        setHorasManoObra(horasManoObra);
        setRespaldoDatos(respaldoDatos);
        setLimpiezaInterna(limpiezaInterna);
        
    }
    
    
    
    
}