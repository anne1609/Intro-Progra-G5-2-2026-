public class ZigZag{
 final int n=3;
 int mat[][];
 ZigZag(){
    mat= new int[n][n];
 }
 void llenarZigZag(){
     int valor=1;
     boolean turno=true;
     int i=0,j=0;
     for(int k=0;k<n*n;){
         if(turno==true){
            while(j>=0 && i<n){
             mat[i][j]=valor++;
             i=i+1;
             j=j-1;
             k++;
            }
            if(i==n){
             i=i-1; 
             j=j+2;
            }else{
             j=j+1;
            }
            
         }else{
             while(i>=0 && j<n){
             mat[i][j]=valor++;
             i=i-1;
             j=j+1;
             k++;
            }
            if(j==n){
             j=j-1; 
             i=i+2;
            }else{
             i=i+1;
            }
         }
         turno=!turno;
     }
    
 }
   void imprimir(){
       for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            System.out.print(mat[i][j] +"\t");
        }
         System.out.println();
      }
   }
   public static void main(String args[]){
     ZigZag z=new ZigZag();
     z.llenarZigZag();
     z.imprimir();
    }
}