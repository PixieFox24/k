/*vc esta fazendo  um trabalho de classfificacao de solo 
apos colher uma amostra e verificar a pontuacao de agua presente nela 
, clasificou a amostrea em 
rochosa se menos ou igual a 10 pontos de agua
firme se mais de 10 pontos e menos ou igual a 40
pantanosa ; se mais de 40 pontos e menos ou igual a 80 pontos 
caso maior invalido
 */
package ifex02;


public class solo {
    private double qua;
    private String tipo;
    public String calcular(double qua){
        this.qua=qua;
         
        if(this.qua<=10){
            this.tipo="rochoso";
        }else{
            if((this.qua>10)&&(this.qua<=40)){
                this.tipo="firme";
                
            }else{
                if((this.qua>40)&&(this.qua<=80)){
                    this.tipo="pantanosa";
                
            }else{
                    this.tipo="invalido";
            }
        }
             
    }
     return this.tipo;       
   }
}
        
