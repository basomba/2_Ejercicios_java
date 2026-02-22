package org.example;

import java.util.Scanner;

public class  Main{
    public static void main(String[]args){
        //Resuelve una ecuación de primer grado : (var1)/var2
        Scanner scanner = new Scanner(System.in);
        System.out.print("ingrese la variable 1 ");
        int var1 = scanner.nextInt();

        System.out.print("ingresa la variable 2 ");
        int var2 = scanner.nextInt();

        int x = (var1)/var2;

        System.out.print("El resultado es: " + x);
        scanner.close();

    }
        }