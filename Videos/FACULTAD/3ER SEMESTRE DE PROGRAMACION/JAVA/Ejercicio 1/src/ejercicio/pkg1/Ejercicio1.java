package ejercicio.pkg1;

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        
        Scanner teclado=new Scanner(System.in);
        float[] notas= new float[5];
        int i;
        float prom=0;
        float notaMayor;
        
        for(i=0;i<5;i++){
            System.out.println("ingrese la nota "+(i+1)+" : ");
            notas[i]= teclado.nextFloat();  
        }
        
        System.out.println("tus notas son:");
        
        for(i=0;i<5;i++){
            System.out.println(notas[i]);
        prom=prom+notas[i];   
    }
        prom=prom/5;
    System.out.println("el promedio es: " + prom);
    
    notaMayor=notas[0];
    for(i=1; i<5;i++) {
        if(notas[i]>notaMayor){
        notaMayor=notas[i];
        
    }
    }
    System.out.println("la nota mas alta es: "+notaMayor);
    
    teclado.close();
}
}