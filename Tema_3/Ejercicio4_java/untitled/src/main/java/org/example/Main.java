package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Recibe la altura y anchura de un rectángulo y calcula su área.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la base del rectangulo ");
        int base = scanner.nextInt();
        System.out.print("Ingrese la altura del rectangulo ");
        int altura = scanner.nextInt();
        int area = base * altura;

        System.out.print("El area del rectangulo es: " + area);
        scanner.close();
    }
}