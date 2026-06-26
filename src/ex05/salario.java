
package ex05;


public class salario {
    
    private double sal,pag ;
    
    public double safinal (double sal){
        this.sal = sal ;
        this.pag = ((this.sal + 50)- (this.sal/100 *10)) ;
        return this.pag;
       

 
    }

}
    
