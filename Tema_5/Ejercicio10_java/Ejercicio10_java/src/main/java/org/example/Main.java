package org.example;


import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        // Suma los 100 números siguientes a un número entero
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un numero positivo ");
        int numero = scanner.nextInt();

        if (numero <= 0){
            System.out.println("El numero debe ser positivo ");
            scanner.close();
            return;
        }int suma = 0;
        for (int i = 1; i <= numero + 100; i++){
            suma += numero + i;
        }
        System.out.println("Los numeros son;  "   +"es  " + " " +numero + suma);
        scanner.close();
    }
}