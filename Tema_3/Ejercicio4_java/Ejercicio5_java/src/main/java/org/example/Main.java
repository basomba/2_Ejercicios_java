package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la base imponible ");
        int baseimponible = scanner.nextInt();
        System.out.print("Ingrese el iva ");
        int iva = scanner.nextInt();
        int importeiva = baseimponible*iva /100;
        int total = baseimponible * importeiva ;

        System.out.print("El total de la factura es: " + total);
        scanner.close();
    }
}