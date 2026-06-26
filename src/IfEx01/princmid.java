
package IfEx01;
import javax.swing.JOptionPane;

public class princmid {
    public static void main (String args) {
    
        mid prin = new mid ();
    
            
        JOptionPane.showMessageDialog(null,"a situacao do aluno é; "+
                prin.calcular(
                        Double.parseDouble(JOptionPane.showInputDialog("Informe a nota 1 : ")),
                        Double.parseDouble(JOptionPane.showInputDialog("Informe a nota 2 : "))

                    ));
    }
}
