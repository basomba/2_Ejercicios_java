package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Escribe un programa que calcule el factorial de un número entero leído por teclado
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un numero ");
        int num = scanner.nextInt();

        long Factorial = 1;

        if (num <= 0) {
            System.out.println("Ingrese un numero mayor a 0");
        } else {

            for (int i = 1; i <= num; i++) {
                Factorial *= i;
            }
            System.out.println("El factorial es " + num + " " + Factorial);
        }

        scanner.close();
    }
}

