
package ex05;
import javax.swing.JOptionPane;

public class prinsal {
        public static void main(String[] args){
        
       salario Salario = new salario();
        
        double sal = Double.parseDouble(JOptionPane.showInputDialog("Informe o salario: "));
     
        JOptionPane.showMessageDialog(null, "o salario final é de: " + Salario.safinal(sal));
    }
    
}
