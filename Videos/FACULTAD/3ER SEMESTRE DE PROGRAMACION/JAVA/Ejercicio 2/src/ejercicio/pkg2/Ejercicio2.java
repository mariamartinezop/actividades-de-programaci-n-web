package ejercicio.pkg2;

import java.util.Scanner;

public class Ejercicio2 {

    
    public static void main(String[] args) {
    
        Scanner teclado= new Scanner(System.in);
        int n;
        float[] notas=new float[n];
        int aprobados=0;
        int desaprobados=0;
        
        for(int i=0;i<n; i++){
        System.out.println("cantidad de notas a ingresar")+(i+1)+":");
        }
        
        for(int i=0;i<n; i++){
            System.out.println("ingrese la nota"+(i+1)+":");
            notas[i]= teclado.nextFloat();
        }
        
        for(int i=0; i<n; i++){
            if(notas[i]>=6){
                aprobados++;
            }
            else{
                desaprobados++;
            }
        }
        
                
    }
    
}
