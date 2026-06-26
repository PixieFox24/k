/*
 * Um funcionário recebe um salário fixo e mais 4% de comissão sobre as vendas.
Faça um programa que receba o salário fixo de um funcionário e o valor de suas vendas,
calcule e mostre a comissão e o salário final do funcionário.
 */
package EX04;

/**
 *
 * @author Aluno
 */
public class Salariovendas {
    
    private double salario, vendas, comissao, salfinal;
    
    public double calcularcomissaoesal(double ven){
        
       
        this.vendas = ven;
        
        this.comissao = (this.vendas * 0.04);
        
        return this.comissao;
    }
    
    public double calcularsalfinal(double sal, double ven){
        
        this.salario = sal;
        this.vendas = ven;
        
      
        this.salfinal = (this.comissao + this.salario);
        
        return this.salfinal;
        
    }
}
