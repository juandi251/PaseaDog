// src/main/java/com/taller/PrincipalAlquiler.java
package com.taller;

import java.util.Scanner;

public class PrincipalAlquiler {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalculadoraAlquiler alquiler = new CalculadoraAlquiler();

        System.out.println("--- Calculadora de Alquiler de Apartamento ---");
        System.out.print("Ingrese el valor por día por persona: ");
        double valorDia = scanner.nextDouble();

        System.out.print("Ingrese la cantidad de personas: ");
        int numPersonas = scanner.nextInt();
        scanner.nextLine(); // Consumir la línea pendiente

        System.out.print("Ingrese la zona de viaje (Area Metropolitana, Oriente, Costa, San Andres): ");
        String zona = scanner.nextLine();

        double costoTotal = 0;

        switch (zona.toLowerCase()) {
            case "area metropolitana":
                costoTotal = alquiler.calcularAlquiler(valorDia, numPersonas);
                break;
            case "oriente":
                costoTotal = alquiler.calcularAlquiler(valorDia, numPersonas, "oriente");
                break;
            case "costa":
                System.out.print("Ingrese el valor del pasaje aéreo por persona a la costa: ");
                double pasajeCosta = scanner.nextDouble();
                costoTotal = alquiler.calcularAlquiler(valorDia, numPersonas, pasajeCosta);
                break;
            case "san andres":
                System.out.print("Ingrese el valor del pasaje aéreo por persona a San Andrés: ");
                double pasajeSanAndres = scanner.nextDouble();
                double tasaAeroportuaria = 50000;
                costoTotal = alquiler.calcularAlquiler(valorDia, numPersonas, pasajeSanAndres, tasaAeroportuaria);
                break;
            default:
                System.out.println("Zona no válida. No se puede calcular el costo.");
                break;
        }

        if (costoTotal > 0) {
            System.out.println("\nEl costo total del alquiler es: $" + costoTotal);
        }

        scanner.close();
    }
}