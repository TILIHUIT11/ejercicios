package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        //Ejercicio 1

        int numero1;
        int numero2;
        int resultado = 0;

        Scanner consola = new Scanner(System.in);
        System.out.print("Ingresa el primer numero: ");
        numero1 = consola.nextInt();
        System.out.print("Ingresa el segundo numero: ");
        numero2 = consola.nextInt();
        
        int repeticiones = numero2;
        
        if (repeticiones < 0) {
            repeticiones = -repeticiones;
        }
        for (int i = 0; i < repeticiones; i++) {
            resultado += numero1;
        }
        if ((numero1 < 0) != (numero2 < 0)) {
            resultado = -resultado;
        }
        System.out.println("El resultado es: " + resultado);
    }
}



