package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       //A partir de dos números introducidos por teclado, incrementa de 7 en 7 empezando por el menor hasta llegar al mayor.
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un numero ");
        int num1 = scanner.nextInt();

        System.out.print("Ingresa un segundo numero ");
        int num2 = scanner.nextInt();

        int menor = Math.min(num1 ,num2);
        int mayor = Math.max(num1, num2);

        System.out.print("Números incrementados de 7 en 7:" + menor + " " + mayor);
        for (int i = menor; i <= mayor; i += 7){
            System.out.print(i + " ");

        }
scanner.close();
    }
}