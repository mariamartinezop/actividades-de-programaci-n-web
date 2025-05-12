
package ejercicio4poo;

import java.util.Scanner;

public class Ejercicio4POO {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Camion[] camiones = new Camion[30];
        int contadorTe = 0;

        for (int i = 0; i < 30; i++) {
            System.out.println("CAMIÓN #" + (i + 1));

            System.out.print("Ingrese la patente: ");
            String patente = teclado.nextLine();

            if (teclado.hasNextLine()) {
                teclado.nextLine(); // 
            }

            System.out.print("Ingrese nombre y apellido del chofer: ");
            String chofer = teclado.nextLine(); 

            System.out.print("Ingrese tipo de carga (madera, yerba o té): ");
            String carga = teclado.nextLine().toLowerCase();

            System.out.print("Ingrese hora de egreso: ");
            String hora = teclado.nextLine();
            
            camiones[i] = new Camion(patente, chofer, carga, hora);

            if (carga.equals("té")) { 
                contadorTe++;
            }

            System.out.println();
        }

        System.out.println("=== LISTADO DE CAMIONES ===");
        for (int i = 0; i < 30; i++) {
            camiones[i].mostrarDatos();
        }

        System.out.println("Cantidad de camiones que cargaron té: " + contadorTe);
    }
}