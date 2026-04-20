package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Dice cuántos dígitos tiene el número introducido.
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un numero te dire por consola la cantidad de digitos ");

        String num = scanner.nextLine();
        int numdigito = num.length();

        System.out.println("los digitos del numero ingresado son: " + numdigito);
    }
}