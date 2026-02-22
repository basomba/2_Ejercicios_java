package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Recibe una cifra en Mb y la convierte a Kb
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa la cifra en mb ");

        int megabyte = scanner.nextInt();

        int kilobyte = megabyte * 1024;

        System.out.print("La cantidad ingresada de megabite a kylobyte " + kilobyte);

        scanner.close();
    }
}