package ejercicios;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        //Manejarlo sin arreglo
        Scanner ejercicio2 = new Scanner(System.in);
        
        System.out.print("Cuantos numeros vas a ingresar?: ");
        int cantidad = ejercicio2.nextInt();

        if(cantidad < 10){
            System.out.print("Debes ingresar al menos 10 números. Intenta de nuevo: ");
            ejercicio2.nextInt();
            return;
        }

        int numeroMenor = Integer.MAX_VALUE;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingresa tus número" + i + ": ");
            int numero = ejercicio2.nextInt();

            if (numero < numeroMenor) {
                numeroMenor = numero;
            }
        }
        if (numeroMenor < 10) {
            System.out.println("El número menor, es menor que 10!");
        } else {
            System.out.println("El número menor es igual o mayor que 10!");
        }
        System.out.println("El número menor es: " + numeroMenor);
        ejercicio2.close();
    }
}
