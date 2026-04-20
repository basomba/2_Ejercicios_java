package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Calcula la media de un conjunto de números. codigo en java
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la cantidad de numeros ");
        int cantidad = scanner.nextInt();

        double suma = 0;
        for (int i = 0; i < cantidad; i++){
            System.out.println("Ingresa los numeros ");
            double numero = scanner.nextDouble();
            suma += numero;
        }
        double nummedia =  suma / cantidad;
        System.out.println("la midad de los numero ingresados es:" + nummedia );
        scanner.close();
    }
}