package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Calcula la media de tres notas
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la primer nota ");
        int nota1 = scanner.nextInt();

        System.out.print("Ingrese la segunda nota ");
        int nota2 = scanner.nextInt();

        System.out.print("Ingrese la tercer nota ");
        int nota3 = scanner.nextInt();

        int media = (nota1 + nota2 + nota3 )/ 3;
        System.out.print("La media de las tres notas ingresadas es " + media);

        scanner.close();
    }
}