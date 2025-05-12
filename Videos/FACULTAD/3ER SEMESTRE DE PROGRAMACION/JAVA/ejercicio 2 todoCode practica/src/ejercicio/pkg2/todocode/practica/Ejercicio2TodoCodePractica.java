
package ejercicio.pkg2.todocode.practica;

import java.util.Scanner;

public class Ejercicio2TodoCodePractica {

   
    public static void main(String[] args) {
       
       Scanner teclado=new Scanner (System.in);
       int contador =0;
       int numero;
       
       System.out.println("Hasta que numero quiere contar: ");
       numero=teclado.nextInt();
       
       while (contador<numero){
           System.out.println(contador+1);
           contador++;
       }
       
                
    }
    
}
