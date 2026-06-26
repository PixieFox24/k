/*
 * Faça um programa que receba o salário de um funcionário
e a porcentagem de aumento.
*Calcule e mostre o salário final.
 */
package EX03;

/**
 *
 * @author Aluno
 */
public class Salario {
    
    private double salario, porcen, salfinal;
    
    public double calcularsalario(double sal, double porcen){
        
        this.salario = sal;
        this.porcen = porcen;
        
        this.salfinal = ((this.salario * (this.porcen/100)) + this.salario);
        
        return this.salfinal;
    }
    
    
}
