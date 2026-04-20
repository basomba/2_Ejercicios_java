package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Main{
    public static void main(String[]args) {
        //Ingrese tres numeros se ordenaran de menor a mayor

        Scanner scanner = new Scanner(System.in);
        int[] numero = new int[3];

        System.out.println("Ingrese el numero 1: ");
        numero[0] = scanner.nextInt();

        System.out.println("Ingrese el numero 2: ");
        numero[1] = scanner.nextInt();

        System.out.println("Ingrese el numero 3: ");
        numero[2] = scanner.nextInt();

        Arrays.sort(numero);

        System.out.println("Los numero ingresados de menor a mayor son : " + numero[0] + " " + numero[1] + " " + numero[2]);

        scanner.close();

    }
}