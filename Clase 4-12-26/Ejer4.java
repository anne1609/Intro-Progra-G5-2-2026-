

public class Ejer4
{
    final int fil=3;
    final int col=2;
    int mat[][]=new int [fil][col];
    Ejer4(){
      for(int i=0;i<fil;i++){
       for(int j=0;j<col;j++){
           mat[i][j]=(int)(Math.random()*100);
       }  
      }  
    }  
    int[] nrosPrimos(){
     int divisor=1;
     int contDivisor=0;  
     int pos=0;
     int primos[]=new int[fil*col]; 
      for(int i=0;i<fil;i++){
       for(int j=0;j<col;j++){
         
          while(divisor<=mat[i][j]){
            if(mat[i][j]%divisor==0){
                contDivisor++;
            }
            divisor++;
          }
          if(contDivisor==2){
              primos[pos]=mat[i][j];
              pos++;
          }
          contDivisor=0;
          divisor=1;
       }  
      }
      return primos;
    }
    void mostrarMatriz(){
     for(int i=0;i<fil;i++){
       for(int j=0;j<col;j++){
          System.out.print(mat[i][j]+"\t"); 
       } 
       System.out.println();
      }  
    }
    void mostrarArreglo(int arreglo[]){
        
        for(int i=0;i<arreglo.length;i++){
            if(arreglo[i]!=0){
                System.out.print(arreglo[i]+" ");
            }
        }
    }
    public static void main(String args[]){
       Ejer4 m=new Ejer4();
       System.out.println("La matriz es:");
       m.mostrarMatriz();
       int primos[]=m.nrosPrimos();
       System.out.println("Nros primos de la matriz: ");
       m.mostrarArreglo(primos);
    }
}
