package ejercicios;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double nota;
        int notas = 20;
        int contador = 0;
        double total = 0;
        double mayoresIgual6 = 0;
        double menores6 = 0;
        int contaMayoresIgual6 = 0;
        int contaMenores6 = 0;
        int contaNotasIgual1 = 0;

            while (contador < notas) {
            System.out.print("Ingrese " + notas + " notas de alumnos (entre 1.0 y 10.0):");
            nota = scan.nextDouble();

            // Validar que la nota esté entre 1 y 10
            if (nota < 1.0 || nota > 10.0) {
                System.out.println("Error: La nota ingresada está fuera del rango permitido.");
                System.out.println("Finalizando Programa");
                scan.close();
                return;
            }

            total += nota;

            if (nota >= 6.0) {
                mayoresIgual6 += nota;
                contaMayoresIgual6++;
            } else {
                menores6 += nota;
                contaMenores6++;
            }

            if (nota == 1.0) {
                contaNotasIgual1++;
            }

            contador++;
        }

        // Resultados
        System.out.println("\n Resultados:");
        System.out.printf("Promedio total: %.2f\n", total / notas);

        if (contaMayoresIgual6 > 0) {
            System.out.printf("Promedio de notas Mayores o Igual que 6: %.2f\n", mayoresIgual6 / contaMayoresIgual6);
        } else {
            System.out.println("No hubo notas Mayores o Iguales a 6.");
        }

        if (contaMenores6 > 0) {
            System.out.printf("Promedio de notas Menores que 6: %.2f\n", menores6 / contaMenores6);
        } else {
            System.out.println("No hubo notas Menores a 6.");
        }

        System.out.println("Cantidad de notas Iguales a 1: " + contaNotasIgual1);

        scan.close();



    }
}
