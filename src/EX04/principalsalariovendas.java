/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package EX04;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class principalsalariovendas {
    
    public static void main(String[] args){
        
        Salariovendas salario = new Salariovendas();
        
        double sal = Double.parseDouble(JOptionPane.showInputDialog("Informe o salario: "));
        double ven = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor das vendas: "));
        JOptionPane.showMessageDialog(null, "A comissão é de: " + salario.calcularcomissaoesal(ven) + "\nO salário final é: " + salario.calcularsalfinal(sal, ven));
    }
}

