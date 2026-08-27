/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author fioal
 */
public class ValidarCantidad {

    private int cantProduct;
    private int repetir;

    public void seleccion() {
        do {
            cantProduct = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cant de productos que desea comprar."));

            if (cantProduct < 1) {
                JOptionPane.showMessageDialog(null,"Cantidad de productos insuficientes.");
                repetir = 1;
            } else {
                JOptionPane.showMessageDialog(null,"Cantidad de productos registrada.");
                repetir = 0;
            }

        } while (repetir == 1);
        JOptionPane.showMessageDialog(null,"Gracias por su compra");

    }//fin del metodo

}//fin de la clase
