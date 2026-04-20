package org.example;


import java.util.Scanner;
import java.util.spi.AbstractResourceBundleProvider;

public class Main{
    public static void main(String[]Args){
         //Dice si un número introducido por teclado es o no primo.
        boolean esPrimo = true;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce un numero te diremos si es primo o no: ");
        int num = scanner.nextInt();

        if (num <= 1){
            esPrimo = false;
        }else {
            for (int i = 2; i <= Math.sqrt(num); i++){
                if (num % i == 0)
                    esPrimo = false;
                break;
            }

            if (esPrimo){
                System.out.println("Es numero primo ");
            }else {
                 System.out.println("No es numero primo ");
            }
            scanner.close();
        }
    }
}
