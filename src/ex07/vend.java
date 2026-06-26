
package ex07;


public class vend {
    private double imp,pf,lucd,prif,perc,perc2 ;
    
     public double lucrofinal(double pf,double perc , double perc2){
         this.perc2=perc2;
         this.perc=perc;
         this.pf=pf;
         this.prif=(this.pf+(this.pf/100 * this.perc)+(this.pf/100 * this.perc2));
        return this.prif;

     
     
    
     
     }
     
      public double lucroditr(double pf,double perc){
         this.perc=perc;
         this.pf=pf;
         this.lucd=(this.pf/100 * this.perc);
        return this.lucd;

     
     
    
     
     }
   
        public double lucroimp(double pf,double perc2){
         this.perc2=perc2;
         this.pf=pf;
         this.imp=(this.pf/100 * this.perc2);
        return this.imp;

     
     
    
     
     }
}
