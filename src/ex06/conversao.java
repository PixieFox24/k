
package ex06;
import javax.swing.JOptionPane;



public class conversao {
           public static void main(String[] args){
        
        princonversao Princonversao = new princonversao ();
         
        double pe = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor de pes para - jardas: "));
        double pe1 = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor de pes para - milha : "));
        double pe2 = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor de pes para - polegadas: "));
     
        JOptionPane.showMessageDialog(null, "a quantidade de pes em jardas   é: " +Princonversao.jard(pe1));
        JOptionPane.showMessageDialog(null, "a quantidade de pes em milhas   é " + Princonversao.milha(pe));
        JOptionPane.showMessageDialog(null, "a quantidade de pes em polegadas   é"+ Princonversao.pole(pe2));
     }
}
