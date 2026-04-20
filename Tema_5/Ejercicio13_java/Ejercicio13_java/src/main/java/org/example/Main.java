package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
    //Pirámide de números. en lenguaje  pidiendo ingresar altura y numero
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese altura ");
        int Altura = scanner.nextInt();

        System.out.println("Ingrese un numero ");
        int Number = scanner.nextInt();

        for (int i = 1; i <= Altura; i++){
            for (int j = 1; j <= Altura - i; j++){
                System.out.print(" ");
            }

            for (int k = 1; k < i; k++){
                System.out.print(Number + " ");
            }
            System.out.println();

        }  scanner.close();
        return;
    }
}