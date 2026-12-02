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
    
    private final String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private String estado;
    private String urgencia;
    private int horasManoObra;
    private boolean respaldoDatos;
    private boolean limpiezaInterna;
    
    
    private static int contadorOrden = 101;
    
    public EquipoReparacion(String nombreCliente, String fallaReportada,String urgencia, 
            int horasManoObra, boolean respaldoDatos, boolean limpiezainterna){
        
        this.codigoOrden = "ORD-" + contadorOrden;
        contadorOrden++;
        
        this.estado = "RECIBIDO";
        
        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        setHorasManoObra(horasManoObra);
        setRespaldoDatos(respaldoDatos);
        setLimpiezaInterna(limpiezainterna);
        
    }
    
    public String getCodigoOrden(){
        
        return codigoOrden;
    }
    
    public String getNombreCliente(){
        
        return nombreCliente;
    }
    
    public void setNombreCliente(String nombreCliente){
        
        if(nombreCliente == null || nombreCliente.trim().isEmpty()){
            
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombreCliente = nombreCliente;
    }
    
    public String getfallaReportada(){
        
        return fallaReportada;
    }
    
    public void setFallaReportada(String fallaReportada){
        
        if(fallaReportada == null || fallaReportada.trim().length() < 5){
            
            throw new IllegalArgumentException("La falla debe tener minimo 5 caracteres");
        }
        this.fallaReportada = fallaReportada;
    }
    
    public String getEstado(){
        
        return estado;
    }
    
    public void setEstado(String estado){
        
        if(estado == null || !(estado.equals("Recibido")
                || estado.equals("En_Diagnostico")
                || estado.equals("Listo_Entrega"))){
            
            throw new IllegalArgumentException("Estado Invalido");
        }
        
        this.estado = estado;
            
    }
    
    public String getUrgencia(){
        
        return urgencia;
    }
    
    public void setUrgencia(String urgencia){
        
        if(urgencia == null || !(urgencia.equals("Normal")
                || urgencia.equals("Prioritario")
                || urgencia.equals("Garantia"))){
            
            throw new IllegalArgumentException("Urgencia Invalida");
        }
        
        this.urgencia = urgencia;
    }
    
    public int getHorasManoObra(){
        
        return horasManoObra;
    }
    
    public void setHorasManoObra(int horasManoObra){
        
        if(horasManoObra < 1 || horasManoObra > 40){
            
            throw new IllegalArgumentException("Las Horas no son validas");
        }
        
        this.horasManoObra = horasManoObra;
    }
    
    public boolean isRespaldoDatos(){
        
        return respaldoDatos;
    }
    
    public void setRespaldoDatos(boolean respaldoDatos){
        
        this.respaldoDatos = respaldoDatos;
    }
    
    public boolean isLimpiezaInterna(){
        
        return limpiezaInterna;
    }
    
    public void setLimpiezaInterna(boolean limpiezaInterna){
        
        this.limpiezaInterna = limpiezaInterna;
    }
    
    public abstract double calcularPresupuesto();
    
    
    public abstract String getEspecificacionTecnica();
    
    protected double aplicarServiciosYUrgencias(double subtotal){
        
        if(isRespaldoDatos()){
            
            subtotal += 200;
        }
        
        if(isLimpiezaInterna()){
            
            
            subtotal += 150;
        }
        
        if(getUrgencia().equalsIgnoreCase("Garantia")){
            
            return 0.00;
        }
        
        if(getUrgencia().equals("Prioritario")){
            
            
            subtotal *= 1.25;
        }
        
        return subtotal;
    
    }
    
}