/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package EX03;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class principalsalario {
    
    public static void main(String[] args){
        
        Salario salario = new Salario();
        
        double sal = Double.parseDouble(JOptionPane.showInputDialog("Informe o salario: "));
        double porcen = Double.parseDouble(JOptionPane.showInputDialog("Informe a porcentagem de aumento (%):"));
        JOptionPane.showMessageDialog(null, salario.calcularsalario(sal, porcen));
    }
}
