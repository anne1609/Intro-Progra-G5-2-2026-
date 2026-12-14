public class Ajedrez
{
    final int tam = 3;
    int mat[][] = new int[tam][tam];

    Ajedrez(){
        int valor = 1;
        for(int i = 0; i < tam; i++){
            for(int j = 0; j < tam; j++){
                mat[i][j] = valor++;
            }
        }
    }

    void mostrarMarizOriginal(){
        System.out.println("Matriz original");
        for(int i = 0; i < tam; i++){
            for(int j = 0; j < tam; j++){
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println();
        }
    }

    void recorrido(){
        System.out.println("Recorrido ajedrez");
        for(int i = 0; i < tam; i++){
            for(int j = 0; j < tam; j++){
                if(i % 2 == 0 && j % 2 == 0){
                    System.out.print(mat[i][j] + "\t");
                }else if(i % 2 != 0 && j % 2 != 0){
                    System.out.print(mat[i][j] + "\t");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        Ajedrez aje = new Ajedrez();
        aje.mostrarMarizOriginal();
        aje.recorrido();
    }
}