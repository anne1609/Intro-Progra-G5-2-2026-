

public class MatrizArriAba
{
    final int tam=6;
    int mat[][]=new int [tam][tam];
    MatrizArriAba(){
     int valor=1;
      for(int j=0;j<tam;j++){
        for(int i=0;i<tam;i++){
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
        MatrizArriAba matriz=new  MatrizArriAba();
        matriz.mostrar();
    }
    
}
