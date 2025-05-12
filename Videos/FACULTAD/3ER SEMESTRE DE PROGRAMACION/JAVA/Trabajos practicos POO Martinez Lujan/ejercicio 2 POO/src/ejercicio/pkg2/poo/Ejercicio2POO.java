
package ejercicio.pkg2.poo;

import java.util.Scanner;


public class Ejercicio2POO {

  
    public static void main(String[] args) {
   
    Scanner teclado=new Scanner(System.in);
    
    System.out.println("cantidad de notas a ingresar: ");
    int cantidad=teclado.nextInt();
    
    int[]notas=new int[cantidad];
    int aprobados=0;
    int desaprobados=0;
    
    for (int i=0;i<cantidad;i++){
        System.out.println("ingrese la nota"+(i+1)+":");
        notas[i]=teclado.nextInt();
        
        if(notas[i]>=6){
            aprobados++;
        }else{
            desaprobados++;
        }

    }
   System.out.println("La cantidad de aprobados es: "+aprobados);
   System.out.println("La cantidad de desaprobados es: "+desaprobados);   
    }
    
}
