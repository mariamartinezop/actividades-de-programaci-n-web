
package ejercicio.pkg5.todocode.pratica;

import java.util.Scanner;

public class Ejercicio5TodoCodePratica {

   
    public static void main(String[] args) {
     
        Scanner teclado=new Scanner(System.in);
        String palabra;
        
        System.out.println("Ingrese SALIR si desea salir: ");
        palabra= teclado.nextLine();
        
        while(!palabra.equalsIgnoreCase("salir")){
        
         System.out.println("La palabra es: "+palabra);
        
        System.out.println("Ingrese SALIR si desea salir");
        palabra= teclado.nextLine();
    }
        System.out.println("Adios y hasta nunca");
    }
    
}
