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
public class ConteoHastaCero {
    private int numero;
    
    public void seleccion()
    {
    numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un número positivo"));
    do{
    JOptionPane.showMessageDialog(null, numero);
    numero = numero -1;
    JOptionPane.showMessageDialog(null, numero);
    }while(numero != 0);
    
    }
}
