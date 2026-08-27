/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author TI-IN
 */
public class ConversionMoneda {
    
    private int cantidad;
    private int opcion;
    private int resultado;
    private int dolar;
    private int euro;
    
    
    public ConversionMoneda(){
        
        cantidad=0;
        opcion=0;
        resultado=0;
        dolar=453;
        euro=528;
        
    }
    
    
    
    public void conversion(){
        
        cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad que desee convertir"));
        opcion = Integer.parseInt(JOptionPane.showInputDialog("Elija a que lo quiere convertir \n1. Dólares \n2. Euros"));
        
        
        switch (opcion){
            
            case 1:
                
                resultado= cantidad/dolar;
                JOptionPane.showMessageDialog(null,"El resultado de la conversion a dólares sería: "+resultado+"$");
                
                break;
                
            case 2:
                
                resultado= cantidad*euro;
                JOptionPane.showMessageDialog(null,"El resultado de la conversion a euros sería: "+resultado+" euros");
                
                break;
                
            default:
                JOptionPane.showMessageDialog(null,"La opcion que digito no es valida");
            
            
        
            
       } 
    }
    
}
