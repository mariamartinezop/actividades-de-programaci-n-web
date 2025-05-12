
package ejercicio.pkg6.todocode.estacionamiento;

import java.util.Scanner;

public class Ejercicio6TodoCodeEstacionamiento {

    public static void main(String[] args) {

        
        Scanner teclado=new Scanner (System.in);
        String patente="";
        int tipoServicio, cantHoras, cont1=0, cont2=0, cont3=0;
        double total, totalDia=0;
        
       
        while(!patente.equalsIgnoreCase("fin")){
        System.out.println("========================================");
        System.out.println("Cual es la patente de su vehiculo: ");
        patente=teclado.nextLine();
        
        if(!patente.equalsIgnoreCase ("fin")){
        
        System.out.println("seleccione el tipo de estacionamiento");
        System.out.println("1) por hora");
        System.out.println("2) media jornada (5horas)");
        System.out.println("3) jornada completa(hasta 10 horas)");
        
        teclado=new Scanner (System.in);
        tipoServicio=teclado.nextInt();
        
        if(tipoServicio<=0||tipoServicio>3){
            System.out.println("No ingreso un servicio correcto, FORRO");  
        }
        else{
            if(tipoServicio==1)
            {
                System.out.println("Indique la cantidad de horas que desea estacionar: ");
                cantHoras=teclado.nextInt();
                total=cantHoras*3;
                System.out.println("Su total es: $"+total+"USD");
                cont1=cont1+1;
                totalDia=totalDia+total;
            }
            else {
                if(tipoServicio==2){
                    System.out.println("El servicio de media jornada es de 5hs y tiene un 5% de descuento");
                    total=15-(15*0.05);
                    System.out.println("El total de tu servicio es:4 $"+total+"USD"); 
                    cont2=cont2+1;
                    totalDia=totalDia+total;
                }
                else{
                    System.out.println("El servicio jornada completa corresponde a 10hs y posee un descuento del 10%");
                    total=30-(30*0.10);
                    System.out.println("Su total es: $"+total+"USD");
                    cont3=cont3+1;
                    totalDia=totalDia+total;
                }
                
            }
            
        }
        System.out.println("*************MUCHAS GRACIAS POR SU COMPRA***************");
        teclado=new Scanner(System.in); 
        }
        } 
                    System.out.println("CIERRE DE CAJA DEL DIA");
            System.out.println("La cantidad de servicios por hora es: "+cont1);
            System.out.println("La cantidad de servicios por Media Jornada es: "+cont2);
            System.out.println("La cantidad de servicios por Jornada Completa es: "+cont3);
            System.out.println("El monto total recaudado por dia es: "+totalDia+"UDS");
    }

}
