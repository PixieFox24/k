/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex07;
import javax.swing.JOptionPane;
public class princpvend {
               public static void main(String[] args){
        
        vend V= new vend ();
         
        double  pf = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor da venda: "));
        double perc = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor do percentual da distribuidora: "));
        double perc2 = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor de imposto : "));
     
        JOptionPane.showMessageDialog(null, "o preco final é: " + V.lucrofinal(pf,perc,perc2)+ "\no valor de imposto cobrado foi de:" + V.lucroimp(pf,perc2) + "\n o valor do lucro da distribuidora foi de: " + V.lucroditr(pf,perc));

     }
    
}
