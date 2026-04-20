package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Pide la base y el exponente y calcula la potencia.
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la base que quieres elevar:");
        int Base = scanner.nextInt();

        System.out.print("Ingresa el exponente: ");
        int Exponente = scanner.nextInt();

        double Resultado = Math.pow(Base, Exponente);

        System.out.println("El resultado de los datos ingresados son: " + Resultado);

        scanner.close();
    }

}