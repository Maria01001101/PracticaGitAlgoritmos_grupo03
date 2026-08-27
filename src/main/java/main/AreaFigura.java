/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author acarr
 */
public class AreaFigura {
    private int area;
    private int longitud;
    private String resultado;
    
    public void Seleccion(){
        area = Integer.parseInt(JOptionPane.showInputDialog("""
                                                            Indique que desea calcular:
                                                            1. Area de un cuarado
                                                            2. Area de un rectangulo"""));
        switch (area){
            case 1:
                longitud = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la longitud"));
                
                JOptionPane.showMessageDialog(null,"El area de su cuadrado es"+longitud);
                break;
            case 2:
                break;
            default:
                break;
            
        }
    }
    
}
