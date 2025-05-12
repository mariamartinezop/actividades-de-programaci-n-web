package ejercicio3poo;

import java.util.Scanner;

public class Ejercicio3POO {

    public static void main(String[] args) {
    
        Scanner teclado=new Scanner (System.in);
        
        System.out.println("Cuantos productos vas a intgresar: ");
        
        int productos=teclado.nextInt();
        int[]cantidad=new int[productos];
        double[] costo=new double[productos];
        
        for (int i=0;i<productos;i++){
            System.out.println("Ingrese cantidad del 1er producto: ");
            cantidad[i]=teclado.nextInt();
            
            System.out.println("Ingrese el costo del 1er producto: ");
            costo[i]=teclado.nextDouble();
            
        }
        for(int i=0;i<productos; i++){
            double total=cantidad[i]*costo[i];
            
            if(total>1000){
                System.out.println("producto "+(i+1)+" total $"+total);
                
            }
        }
    }
    
}
