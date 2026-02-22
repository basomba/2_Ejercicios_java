package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //calcular el total de una factura a partir de la base imponible
        Scanner scanner = new Scanner(System.in);
        System.out.print("ingresa el monto de dinero para calcular total de la factura ");
        int baseimponible = scanner.nextByte();
        int iva = 20;
        int total =(baseimponible+iva);

        System.out.print("El total de la factura es " + total);
    }
}