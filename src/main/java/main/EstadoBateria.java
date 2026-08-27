/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author UCR
 */
public class EstadoBateria {
    private int porcentaje;
    private int repetir;
    public void seleccion(){
        porcentaje = Integer.parseInt(JOptionPane.showInputDialog("Digite el porcentaje de su bateria"));
        
        if (porcentaje >= 20){
            JOptionPane.showMessageDialog(null, "El nivel de bateria es suficiente");
            repetir = 1;
        }else if (porcentaje < 20){
            JOptionPane.showMessageDialog(null, "El nivel de bateria es insuficiente , porfavor conecte el dispositivo");
            repetir = 1;
        }
        }
        }
   
    

