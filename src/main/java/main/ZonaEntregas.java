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
public class ZonaEntregas {
    
    private int direccion;
    
    public void Seleccion(){
        direccion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la zona de entregas en la que se encuentra: \n 1. Cercana \n 2. Intermedia \n 3.Lejana"));
        
        switch (direccion){
            
            case 1:
                JOptionPane.showMessageDialog(null, "Su zona de entregas es cercana, su costo sera de $1 000");
                break;
                
            case 2:
                JOptionPane.showMessageDialog(null, "Su zona de entregas es intermedia, su costo sera de $2 000");
                break;
                
            case 3:
                JOptionPane.showMessageDialog(null, "Su zona de entregas es lejana, su costo sera de $3 500");
                break;
                
            default:
                JOptionPane.showMessageDialog(null, "Lo sentimos, pero esa opcion es invalida");
                break;
        }

    }
    
}
