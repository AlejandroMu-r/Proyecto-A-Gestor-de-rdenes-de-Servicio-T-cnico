/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;
import java.util.ArrayList;
import Modelo.EquipoReparacion;
/**
 *
 * @author aleja
 */
public class GestorTaller {
    
    
    private ArrayList<EquipoReparacion> ordenes;
    
    public GestorTaller(){
        
        ordenes = new ArrayList<>();
    }
    
    public void registrarOrden(EquipoReparacion equipo){
        
        ordenes.add(equipo);
        
    }
    
    public ArrayList<EquipoReparacion> getOrdenes(){
        
        return new ArrayList<>(ordenes);
    }
    
    public ArrayList<EquipoReparacion> filtrarPorEstado(String estado){
        
        ArrayList<EquipoReparacion> filtradas = new ArrayList<>();
        
        for(EquipoReparacion equipo : ordenes){
            
            if(estado.equals("TODOS") || equipo.getEstado().equals(estado)){
                
                filtradas.add(equipo);
            }
        }
        
        return filtradas;
    }
    
    public double calcularRecaudacionTotal(){
        
        double total = 0;
        
        for(EquipoReparacion equipo : ordenes){
            
            total += equipo.calcularPresupuesto();
        }
        
        return total;
    }
    
    public void avanzarEstado(EquipoReparacion equipo){
        
        if(equipo.getEstado().equals("RECIBIDO")){
            
            equipo.setEstado("EN_DIAGNOSTICO");
        }
        else if(equipo.getEstado().equals("EN_DIAGNOSTICO")){
            
            equipo.setEstado("Listo_Entrega");
        }
        else{
            
            throw new IllegalArgumentException("El equipo ya esta listo para entrega");
        }
            
            //HELLOOOOOOOO
        
        
        
    }
}
