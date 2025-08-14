package ejercicios;

import java.util.Scanner;

public class Restaurante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalVentas = 0;
        int opcion = 0;

        while (opcion != 3) {
            // Mostrar menú
            System.out.println("\n*** MENÚ DEL CAJERO ***");
            System.out.println("1. Registrar un pedido");
            System.out.println("2. Mostrar el total de ventas");
            System.out.println("3. Salir del sistema");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el precio del pedido: ");
                    double precio = sc.nextDouble();

                    if (precio > 0) {
                        totalVentas += precio;
                        System.out.println("Pedido registrado correctamente.");
                    } else {
                        System.out.println("El precio debe ser positivo.");
                    }
                    break;

                case 2:
                    System.out.printf("El Total de ventas es de: $%.2f\n", totalVentas);
                    break;

                case 3:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta nuevamente.");
            }
        }
        sc.close();


    }
}
