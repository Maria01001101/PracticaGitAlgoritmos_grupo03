/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Algoritmos;

import javax.swing.JOptionPane;

/**
 *
 * @author UCR
 */
public class CostoEnvios {
    private double peso;
   public String seleccion (){
   peso = Doubleger.parseDuble(JOptionPane.showImputDialog("ingrese el peso del paquete:  / minimo de 1 kilo para realizar envios"));
   if (peso > 5){
   return "El costo de su envio es de 3000 colones";
   }else if (peso < 5){
   return "El costo del envio es de 1500";
   }else{
   return "El peso no cumple el minimo solicitado";
           } 
   }
   
    
}
//(JOptionPane.showImputDialog("ingrese el peso del paquete:  / minimo de 1 kilo para realizar envios"));