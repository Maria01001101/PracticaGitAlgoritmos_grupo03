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
public class JornadaAcademica {
    private int horario;
     
    public void Seleccion(){
        
        horario = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la jornada de su horario: \n 1. Mañana \n 2. Tarde \n 3. Noche"));
        switch (horario){
            case 1:
                JOptionPane.showMessageDialog(null, "Su horario es de 8 am hasta 11:50 am");
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "Su horario es de 1 pm hasta 5:50 pm");
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "Su horario es de 7 pm hasta 11:50 pm");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opcion invalida");
                break;
        }//fin del switch
    }// fin de Seleccion
}// fin de la clase JornadaAcademica
