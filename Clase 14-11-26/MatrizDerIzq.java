

public class MatrizDerIzq
{
    final int tam=6;
    int mat[][]=new int [tam][tam];
    MatrizDerIzq(){
     int valor=1;
      for(int i=0;i<tam;i++){
        for(int j=tam-1;j>=0;j--){
            mat[i][j]=valor++;
        }
     }
    }
    void mostrar(){
     for(int i=0;i<tam;i++){
        for(int j=0;j<tam;j++){
            System.out.print(mat[i][j] + "\t");
        }
          System.out.println();
     }
    }
    public static void main(String args[]){
        MatrizDerIzq matriz=new  MatrizDerIzq();
        matriz.mostrar();
    }
    
}
