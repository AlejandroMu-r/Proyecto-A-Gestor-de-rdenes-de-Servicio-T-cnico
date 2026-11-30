/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorordenesdeservicio;

/**
 *
 * @author aleja
 */
public class Laptops extends EquipoReparacion {
    
   private boolean esGamer;
   private boolean requiereRepuestoImportado;
   
   public Laptop(String nombreCliente, String fallaReportada, String urgencia, int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, boolean esGamer, boolean requiereRepuestoImportado){
       
       super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
       
       setEsGamer(esGamer);
       setRequiereRepuestoImportado(requiereRepuestoImportado);
   }
   
   public boolean isesGamer(){
       
       return esGamer;
   }
   
   public void setEsGamer(boolean esGamer){
   
   this.esGamer = esGamer;
        
}
   
   public boolean isRequiereRepuestoImportado(){
       
       
       return requiereRepuestoImportado;
   }
   
   public void setRequiereRepuestoImportad(boolean requiereRepuestoImportado){
       
       
       this.requiereRepuestoImportado = requiereRepuestoImportado;
   }
   
   @Override
   
   public double calcularPresupuesto(){
       
       
       double precioHora;
       
       if(esGamer == true){
           
           precioHora = 500;
       }
       
       
   }
   
   
   

}
