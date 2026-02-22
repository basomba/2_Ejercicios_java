package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Recibe un número de pesetas y lo convierte a euros
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa el numero de pesetas que quieres convertir a euro: ");
        double euro = scanner.nextDouble();
        double Conversor = euro / 166386;
        System.out.print("El total convertido a euro es: " + Conversor);

    }
}