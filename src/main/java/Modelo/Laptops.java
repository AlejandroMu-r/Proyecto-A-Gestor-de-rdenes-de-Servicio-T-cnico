/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Modelo.EquipoReparacion;

/**
 *
 * @author aleja
 */
public class Laptops extends EquipoReparacion {
    
   private boolean esGamer;
   private boolean requiereRepuestoImportado;
   
   public Laptops(String nombreCliente, String fallaReportada, String urgencia, int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, boolean esGamer, boolean requiereRepuestoImportado){
       
       super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
       
       setEsGamer(esGamer);
       setRequiereRepuestoImportado(requiereRepuestoImportado);
   }
   
   public boolean isEsGamer(){
       
       return esGamer;
   }
   
   public void setEsGamer(boolean esGamer){
   
   this.esGamer = esGamer;
        
}
   
   public boolean isRequiereRepuestoImportado(){
       
       
       return requiereRepuestoImportado;
   }
   
   public void setRequiereRepuestoImportado(boolean requiereRepuestoImportado){
       
       
       this.requiereRepuestoImportado = requiereRepuestoImportado;
   }
   
   @Override
   
   public double calcularPresupuesto(){
       
       
       double precioHora;
       
       if(esGamer == true){
           
           precioHora = 500;
       }
       else{
           
           precioHora = 350;
       }
       
       double total = getHorasManoObra()*precioHora;
       
       if(requiereRepuestoImportado == true){
           
           total = total+1200;
       }
       
       
       return aplicarServiciosYUrgencias(total);
   }
   
   @Override
   
   public String getEspecificacionTecnica(){
       
       return "Tipo de equipo: Laptop " + "\n Es Gamer: " + esGamer + "\n Requiere repuestos Importados: " + requiereRepuestoImportado;
    
    
}
   
   
   

}
