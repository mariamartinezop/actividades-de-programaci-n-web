package ejercicio.todo.code.pkg2;

import java.util.Scanner;

public class EjercicioTodoCode2 {

 
    public static void main(String[] args) {
    //variables
        int cantidadProducto;
        Scanner teclado= new Scanner (System.in);
        
        //ingresar dato por teclado
        System.out.println("Ingrese la cantidad de paquetes");
        cantidadProducto= teclado.nextInt();
        
        if (cantidadProducto<5){
            
            System.out.println("No se permiten compra menor a 5, compra no seas rata");
        }
        else{
            if(cantidadProducto>=5&&cantidadProducto<=15){
             System.out.println("El costo del envio es de 10 USD");
            }
            else{
                System.out.println("El envio es gratis");
            }
        }
        
            }
            
        }
    
   