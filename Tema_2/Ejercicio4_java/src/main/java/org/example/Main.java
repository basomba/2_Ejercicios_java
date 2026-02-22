package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Conversor de pesos a dolares
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa la cantidad de pesos que quiere convertir a dolar , partiendo que un dolar es 1400 pesos");
        int pesos = scanner.nextInt();
        int conversion = (pesos / 1400);

        System.out.print("La cantidad en dolares es : " + conversion);
    }
}