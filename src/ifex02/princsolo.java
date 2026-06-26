
package ifex02;
import javax.swing.JOptionPane;

public class princsolo {
    public static void main (String args[]) {
    solo prin=new solo();
    
    JOptionPane.showMessageDialog(null,prin.calcular(
            Integer.parseInt(JOptionPane.showInputDialog("informe a qauntidade de agua no solo "))));
    };
    
    
}
