public class Aluno
{ 
    private String nome;    
    private int idade;    
    private String Matricula;     
    private String serie;    
    private String turma;    
    private float nota1;    
    private float nota2;    
    private float nota3;    
    private float nota4;
    private float notaFinal;    
    private int frequencia;
    private float POO;
    
    
    
     public Aluno()
     {   nome= "Anthony";
         idade= 17;
         Matricula= "2233456645";
         serie= "2ºAno";
         turma= "tecnico";
         nota1= 6;
         nota2= 7;
         nota3= 9;
         nota4= 2;
         frequencia=80;
         
     }
         
      public void setNome(String novo_nome){
        nome = novo_nome;
    }
         
     public void setidade(int nova_idade){
        idade =nova_idade;
    }
    
    public void setnota1(float nova_nota1){
        nota1=nova_nota1;
    }
    
     public void setnota2(float nova_nota2){
        nota2=nova_nota2;
    }
    
     public void setnota3(float nova_nota3){
        nota3=nova_nota3;
    }
    
     public void setnota4(float nova_nota4){
        nota4=nova_nota4;
    }
    
    
     public String getNome()  {
        return nome;
    }
    
    public int getidade(){
        return idade;
    }
    
     public float getPOO(){
         return POO;
     }
    
    public float getnota1(){
        return nota1;
    }
    
     public float getnota2(){
        return nota2;
    }
    
     public float getnota3(){
        return nota3;
    }
    
    public float notaFinal(){
        notaFinal= (nota1+nota2+nota3+nota4) /4;
        return notaFinal;
    }
    
    public float getpoo(){
        POO = (nota1+nota2+nota3+nota4) /4;
        return POO;
    }
    
    public float getnotaFinal(){
        return notaFinal;
    }
     
    
    public String isnotaFinal(){
   if(notaFinal >=6 ) {
        return "aprovado";
   }else{
       return "reprovado";
   }
}

}