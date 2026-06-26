/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ifex03;
import javax.swing.JOptionPane;

public class principalquatronumeros {
       public static void main (String[] args) {
    
        quatronumeros prin = new quatronumeros ();
    
            
        JOptionPane.showMessageDialog(null,
                        prin.calcular(
                        (Integer.parseInt(JOptionPane.showInputDialog("Informe o n1 : "))),
                        (Integer.parseInt(JOptionPane.showInputDialog("Informe o n2 : "))),
                        (Integer.parseInt(JOptionPane.showInputDialog("Informe o n3 : "))),
                        (Integer.parseInt(JOptionPane.showInputDialog("Informe o n4 : ")))
                    ));
    }
    
}
