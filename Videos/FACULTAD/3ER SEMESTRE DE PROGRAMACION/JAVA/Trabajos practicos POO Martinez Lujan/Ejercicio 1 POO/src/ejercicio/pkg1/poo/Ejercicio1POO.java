package ejercicio.pkg1.poo;

import java.util.Scanner;

public class Ejercicio1POO {

    public static void main(String[] args) {
        
    Scanner teclado=new Scanner(System.in);
    
    int [] notas=new int[5];
    int suma=0;
    double promedio;
    
    
    for(int i=0;i<5;i++){
        System.out.println("Ingrese la nota: "+(i+1)+":");
        notas[i]=teclado.nextInt(); 
         suma = suma + notas[i];
    }
    promedio=suma/notas.length;
    System.out.println("El promedio es:"+promedio);
    
    
    int mayor=notas[0];
    
    for (int i=1;i<notas.length;i++){
        if(notas[i]>mayor){
            mayor=notas[i];         
    }
    }
    System.out.println("la nota mas alta es: "+mayor);
}
}
