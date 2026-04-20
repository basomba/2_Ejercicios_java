package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Bucle infinito para repetir la consulta
        while (true) {
            System.out.println("\n--- Nuevo Horóscopo ---");
            System.out.print("Ingrese el mes de nacimiento (1-12) o 0 para salir: ");
            int mes = scanner.nextInt();

            // Condición de salida
            if (mes == 0) {
                System.out.println("Saliendo del programa...");
                break;
            }

            System.out.print("Ingrese el dia de nacimiento: ");
            int dia = scanner.nextInt();

            switch (mes) {
                case 1: // Enero
                    if (dia <= 19) { // Hasta el 19 es Capricornio
                        System.out.print("Signo: Capricornio");
                    } else {
                        System.out.print("Signo: Acuario");
                    }
                    break;
                case 2: // Febrero
                    if (dia <= 18) { // Hasta el 18 es Acuario
                        System.out.print("Signo: Acuario");
                    } else {
                        System.out.print("Signo: Piscis");
                    }
                    break;
                case 3: // Marzo
                    if (dia <= 20) { // Hasta el 20 es Piscis
                        System.out.print("Signo: Piscis");
                    } else {
                        System.out.print("Signo: Aries");
                    }
                    break;
                case 4: // Abril
                    if (dia <= 19) { // Hasta el 19 es Aries
                        System.out.print("Signo: Aries");
                    } else {
                        System.out.print("Signo: Tauro");
                    }
                    break;
                case 5: // Mayo
                    if (dia <= 20) { // Hasta el 20 es Tauro
                        System.out.print("Signo: Tauro");
                    } else {
                        System.out.print("Signo: Géminis");
                    }
                    break;
                case 6: // Junio
                    if (dia <= 20) { // Hasta el 20 es Géminis
                        System.out.print("Signo: Géminis");
                    } else {
                        System.out.print("Signo: Cáncer");
                    }
                    break;
                case 7: // Julio
                    if (dia <= 22) { // Hasta el 22 es Cáncer
                        System.out.print("Signo: Cáncer");
                    } else {
                        System.out.print("Signo: Leo");
                    }
                    break;
                case 8: // Agosto
                    if (dia <= 22) { // Hasta el 22 es Leo
                        System.out.print("Signo: Leo");
                    } else {
                        System.out.print("Signo: Virgo");
                    }
                    break;
                case 9: // Septiembre
                    if (dia <= 22) { // Hasta el 22 es Virgo
                        System.out.print("Signo: Virgo");
                    } else {
                        System.out.print("Signo: Libra");
                    }
                    break;
                case 10: // Octubre
                    if (dia <= 22) { // Hasta el 22 es Libra
                        System.out.print("Signo: Libra");
                    } else {
                        System.out.print("Signo: Escorpio");
                    }
                    break;
                case 11: // Noviembre
                    if (dia <= 21) { // Hasta el 21 es Escorpio
                        System.out.print("Signo: Escorpio");
                    } else {
                        System.out.print("Signo: Sagitario");
                    }
                    break;
                case 12: // Diciembre
                    if (dia <= 21) { // Hasta el 21 es Sagitario
                        System.out.print("Signo: Sagitario");
                    } else {
                        System.out.print("Signo: Capricornio");
                    }
                    break;
                default:
                    System.out.print("Mes inválido. Por favor ingrese un valor entre 1 y 12.");
            }
            System.out.println(); // Salto de línea para separar las iteraciones
        }
        scanner.close();
    }
}
