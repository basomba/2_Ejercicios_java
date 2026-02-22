package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Muestra la suma, resta, multiplicación y división
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un numero ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingresa otro numero ");
        double num2 = scanner.nextDouble();

        double suma = num1 + num2;
        double resta = num1 - num2;
        double multiplicacion = num1 * num2;
        double division = num1 / num2;

        System.out.println("La suma de los numeros es: " + suma);
        System.out.println("La resta de los numero es " + resta);
        System.out.println("La multiplicacion de los numeros es " + multiplicacion);
        System.out.println("La divicion de dos numeros es " + division);

        scanner.close();
    }
}