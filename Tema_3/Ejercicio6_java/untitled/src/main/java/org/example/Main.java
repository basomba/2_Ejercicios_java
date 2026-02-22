package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Recibe la base y altura de un cono y calcula su volumen
        //V=pi*r*2*h/6
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la base del cono");
        int base = scanner.nextInt();

        System.out.print("Ingresa la altura del cono");
        int altura = scanner.nextInt();

        double volumen = (Math.PI * Math.pow(base, 2) * altura / 3);

        System.out.print("Elvolumen del cono es " + volumen);

        scanner.close();
    }
}