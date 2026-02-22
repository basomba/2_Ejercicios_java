package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args) {
        //Recibe dos números y los multiplica
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el primer numero ");
        int primernum = scanner.nextInt();

        System.out.print("Ingresa el segundo numero ");
        int segundonum = scanner.nextInt();

        int total = primernum*segundonum;
        System.out.print("la multiplicacion de los numero ingresados son: " + total);

        scanner.close();

    }
}