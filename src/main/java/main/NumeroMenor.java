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
public class NumeroMenor {
    private int numero1;
    private int numero2;
    
    public String Seleccion(){
        numero1 = Integer.parseInt(JOptionPane.showInputDialog("indique el primer numero"));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("indique el Segundo numero"));
        
        if (numero1 > numero2){
        return "El primer numero es mayor";
        } else if(numero2 > numero1){
        return "El segundo numero es mayor";
        }else {
        return "Ambos Numeros son iguales";
        }      
    }
}
