package ejercicio.todo.code1;
//operadores ternario

import java.util.Scanner;

public class EjercicioTodoCode1 {

    public static void main(String[] args) {
    //a un alumno se le dice aprobado o desaprobado depende su promedio
 
    //variables
    double promedio;
    String condicionFinal;
    Scanner teclado = new Scanner(System.in);
    
    //ingresar dato por teclado
    System.out.println ("Ingrese el promedio del alumno: ");
    promedio= teclado.nextDouble();
    
    //operadores ternarios
    
    condicionFinal= (promedio >=6)? "Aprobado":"Desaprobado";
    
    System.out.println("La condicion de alumno es: "+condicionFinal);
    
    
    
    
  
     
     
    }
    
}
