package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //En una lista de 10 números, dice cuál es positivo y cuál negativo

        Scanner scanner = new Scanner(System.in);
        int [] numeros = new int[10];
        System.out.println("Ingresa diez numeros ");

        for (int i = 0; i < 10; i++){
            System.out.println("Numeros " + (i + 1));
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Resultado ");
        for (int i = 0; i < 10; i++){
            if (numeros[i] > 0){
                System.out.println("Es positivo ");
            } else if (numeros[i] < 0) {
                System.out.println("Es negativo");
            }else {
                System.out.println("Error");
            }
        }
        scanner.close();
    }
}