import java.util.Scanner;
public class Numeros
{
 final int tam=5;
 int ocurrencias[]=new int[tam];
 int mayores[]=new int[tam];  
 int menores[]=new int[tam]; 
 int sumas[]=new int[tam];  
 double promedios[]=new double[tam];
 int n,num;
 int sumaGeneral=0;
 double promedioGeneral;
 Numeros(){
    Scanner sc=new Scanner(System.in);
    System.out.println("Introduzca cant de nros");
    n=sc.nextInt();
    for(int i=0;i<n;i++){
     System.out.println("Introduzca un nro entre 0 y 100");
     num=sc.nextInt();
     if(num>=0 && num<=100){
         operaciones();
         sumaGeneral=sumaGeneral+num;
     }else{
      System.out.println("Nro invalido, ingrese un nro entre 0 y 100");
      i--;
     }
    }
 }
 void operaciones(){
    if(num>=0 && num<=20){
        ocurrencias[0]=ocurrencias[0] + 1;
        sumas[0]=sumas[0]+num;
        mayor(0);
        menor(0);
    }else if(num>=21 && num<=40){
        ocurrencias[1]=ocurrencias[1] + 1;
        sumas[1]=sumas[1]+num;
        mayor(1);
        menor(1);
    }else if(num>=41 && num<=60){
        ocurrencias[2]=ocurrencias[2] + 1;
        sumas[2]=sumas[2]+num;
        mayor(2);
        menor(2);
    }else if(num>=61 && num<=80){
        ocurrencias[3]=ocurrencias[3] + 1;
        sumas[3]=sumas[3]+num;
        mayor(3);
        menor(3);
    }else if(num>=81 && num<=100){
        ocurrencias[4]=ocurrencias[4] + 1;
        sumas[4]=sumas[4]+num;
        mayor(4);
        menor(4);
    }
 }
 void mayor(int pos){
    if(num>mayores[pos]){
        mayores[pos]=num;
    }
 }
 void menor(int pos){
    if(ocurrencias[pos]==1||num<menores[pos]){
        menores[pos]=num;
    }
 }
void calcularPromedios(){
    for(int i=0; i<tam;i++){
       if(ocurrencias[i]!=0){
           promedios[i]=(double)sumas[i]/ocurrencias[i];
       } 
    }
   promedioGeneral=(double)sumaGeneral/n;
    
 }
 void mostrar(){
    System.out.println("Rango 1: "+ ocurrencias[0] +" ocurrencias      " +"Promedio del rango 1: "+promedios[0] );
    System.out.println("Rango 2: "+ ocurrencias[1] +" ocurrencias      " +"Promedio del rango 2: "+promedios[1]);
    System.out.println("Rango 3: "+ ocurrencias[2] +" ocurrencias      " +"Promedio del rango 3: "+promedios[2]);
    System.out.println("Rango 4: "+ ocurrencias[3] +" ocurrencias      " +"Promedio del rango 4: "+promedios[3]);
    System.out.println("Rango 4: "+ ocurrencias[4] +" ocurrencias      " +"Promedio del rango 5: "+promedios[4]);
    
    System.out.println("Promedio general: "+ promedioGeneral);
    System.out.println("Mayor del Rango1: "+ mayores[0] +"        " +"Menor del Rango1: "+menores[0] );
    System.out.println("Mayor del Rango2: "+ mayores[1] +"        " +"Menor del Rango2: "+menores[1] );
    System.out.println("Mayor del Rango3: "+ mayores[2] +"        " +"Menor del Rango3: "+menores[2] );
    System.out.println("Mayor del Rango4: "+ mayores[3] +"        " +"Menor del Rango4: "+menores[3] );
    System.out.println("Mayor del Rango5: "+ mayores[4] +"        " +"Menor del Rango5: "+menores[4] ); 
 }
 void histograma(){
    for(int i=0;i<tam;i++){
         System.out.print("Rango" +(i+1)+":");
        for(int j=0;j<ocurrencias[i];j++){
            System.out.print("*");
        }
        System.out.println();
   }
 }
 public static void main(String args[]){
     Numeros numeros=new Numeros();
     numeros.calcularPromedios();
     numeros.mostrar();
     numeros.histograma();
 }
}


