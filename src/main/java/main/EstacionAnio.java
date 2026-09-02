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
public class EstacionAnio {
    
    public static void mostrarEstacion(){
        
        int opcion = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese una opcion del 1 al 4")
             );
  
    switch (opcion){
        case 1:
            JOptionPane.showMessageDialog(null, "verano");
            break;
         case 2:
            JOptionPane.showMessageDialog(null, "otoño");
            break;  
        case 3:
            JOptionPane.showMessageDialog(null, "inverno");
            break;
         case 4:
            JOptionPane.showMessageDialog(null, "primavera");
            break;  
         default:
            JOptionPane.showMessageDialog(null, "Intente otra vez");
            break;    
}
}
}