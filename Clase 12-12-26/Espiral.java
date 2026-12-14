public class Espiral
{
    final int tam = 3;
    int mat[][] = new int[tam][tam];

    Espiral(){
        int valor = 1;
        for(int i = 0; i < tam; i++){
            for(int j = 0; j < tam; j++){
                mat[i][j] = valor++;
            }
        }
    }
    
    void mostrarMatrizOri(){
        System.out.println("Matriz original: ");
        for(int i = 0; i < tam; i++){
            for(int j = 0; j < tam; j++){
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
    void recorrido(){
        int ini = 0;
        int fin = tam;
        int valor = 1;
        System.out.println("Recorrido: ");
        while(ini < fin){
            //Izq-der
            for(int j = ini; j < fin; j++){
                System.out.print(mat[ini][j] + "\t");
            }
            //System.out.println();

            //arri -aba
            for(int i = ini+1; i < fin; i++){
                 System.out.print(mat[i][fin-1] + "\t");
            }
            //System.out.println();

            //der-izq
            for(int j = fin-2; j >= ini; j--){
                 System.out.print(mat[fin-1][j] + "\t");
            }
           // System.out.println();

            //aba-arri
            for(int i = fin-2; i > ini; i--){
               System.out.print( mat[i][ini]+ "\t");
            }
            //System.out.println();

            ini = ini+1;
            fin = fin-1;
        }
    }

    public static void main(String args[]){
        Espiral esp = new Espiral();
         esp.mostrarMatrizOri();
        esp.recorrido();
       
    }
}