package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Pide un número y devuelve día de la semana.

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un numero del 1 al 7 y devolveremos dias de la semana ");

        int numero = scanner.nextInt();

        switch (numero){
            case 1:
                System.out.print("lunes");
                break;
            case 2:
                System.out.print("martes");
                break;
            case 3:
                System.out.print("miercoles");
                break;
            case 4:
                System.out.print("jueves");
                break;
            case 5:
                System.out.print("viernes");
                break;
            case 6:
                System.out.print("sabado");
                break;
            case 7:
                System.out.print("domingo");
                break;
            default:
                System.out.print("Error dato invalido");
        }
    }
}