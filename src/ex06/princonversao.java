
package ex06;


public class princonversao {
        private double mi,jar,po,pe,pe2,pe1 ;
    
    public double pole (double pe2){
        this.pe2 = pe2 ;
        this.po=(this.pe2 * 12);
        
        
        
        return this.po;
    }
    public double milha (double pe1){
        this.pe1 = pe1 ;
        this.mi=((this.pe1/3)/ 1760);
        
        
        
        return this.mi;
    }
    public double jard (double pe){
        this.pe = pe ;
        this.jar=(this.pe / 3);
        
        
        
        return this.jar;
    }
}
