/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos;

import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class ServicioLavado {
    private int servicio;
    
    public void seleccion(){
        servicio=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el tipo de servicio que desea: \n1.Lavado basico \n2.Lavado completo \n3.Lavado y Encerado"));
        
        switch (servicio) {
            case 1:
                JOptionPane.showMessageDialog(null, "Lavado basico: ₡4 000");
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "Lavado completo: ₡7 000");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Lavado y encerado: ₡10 000");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opcion Incorrecta");
                break;
        }
    }
    
}
