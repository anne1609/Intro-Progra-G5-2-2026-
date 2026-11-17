

public class MatrizAbaArri
{
    final int tam=6;
    int mat[][]=new int [tam][tam];
    MatrizAbaArri(){
     int valor=1;
      for(int j=0;j<tam;j++){
        for(int i=tam-1;i>=0;i--){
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
        MatrizAbaArri matriz=new  MatrizAbaArri();
        matriz.mostrar();
    }
    
}
