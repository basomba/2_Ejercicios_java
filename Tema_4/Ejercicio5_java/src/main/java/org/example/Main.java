package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Calcula el tiempo que tardará un objeto en caer desde una altura h.

        Scanner scanner  = new Scanner(System.in);
        System.out.print("Introduce la altura ");

        double g = 9.81;
        double h = scanner.nextDouble();
        double t = Math.sqrt((2*h)/g);

        System.out.print("El calculo de la altura ingresada es " + t);
        scanner.close();
    }
}