/*
 usuario digita 3 numero s em ordem crescente e o quarto obrugatoriamente deve estar em ordem crescentes
 */
package ifex03;

public class quatronumeros {
    private double n1,n2,n3,n4;
    private String resposta;
            public String calcular (double n1, double n2, double n3 , double n4){
                this.n1=n1;
                this.n2=n2;
                this.n3=n3;
                this.n4=n4;
        if((this.n4<this.n3)){
           this.resposta="a oordem decresente é" + this.n3 +"-"+ this.n4+"-" + this.n2+ "-" + this.n1;
        }else{ if((this.n4<this.n2)&&(this.n4>this.n3)){
           this.resposta="a oordem decresente é" + this.n3 +"-"+ this.n2+"-" + this.n4+ "-" + this.n1;
        }else{ if((this.n4<this.n1)&&(this.n4>this.n2)){
           this.resposta="a oordem decresente é" + this.n3 +"-"+ this.n2+"-" + this.n1+ "-" + this.n4;
        }else{
            this.resposta="a oordem decresente é" + this.n4 +"-"+ this.n3+"-" + this.n2+ "-" + this.n1;
            }
            
            }
        }
     return this.resposta;
    }
            
}
                
                                
  
    

