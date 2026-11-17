

public class MatrizIzqDer
{
    final int tam=6;
    int mat[][]=new int [tam][tam];
    MatrizIzqDer(){
     int valor=1;
      for(int i=0;i<tam;i++){
        for(int j=0;j<tam;j++){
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
        MatrizIzqDer matriz=new  MatrizIzqDer();
        matriz.mostrar();
    }
    
}
