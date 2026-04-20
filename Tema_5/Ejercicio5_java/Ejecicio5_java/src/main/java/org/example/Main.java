package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        // Ingresa cinco números "al cubo y al cuadrado" individualmente
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un numero base ");
        int numbase = scanner.nextInt();

        for (int i = numbase; i < numbase + 5; i++){
            int cuadrado = i*i;
            int cubo = i*i*i;
            System.out.println("Numero: " + i + "cuadrado:" + cuadrado + " | " + " cubo:" + cubo);
        }
        scanner.close();
    }
}