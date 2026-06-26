
package IfEx01;


public class mid {
    private double n1,n2,media ;
    private String resposta;
    public String calcular(double n1, double n2){
            this.n1=n1;
            this.n2=n2;
            this.media=(this.n1 + this.n2)/2;
                
            if (this.media >= 6){
                this.resposta = "Aprovado";
                
            }else{
                if ((this.media >= 4)&&(this.media < 6)){
                this.resposta = "Aprovado";
            }else{
                    this.resposta ="reprovado";
                    }
             
    
    
        }
            return this.resposta;
    }
}
