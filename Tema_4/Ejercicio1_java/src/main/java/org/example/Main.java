package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Pide día de la semana y devuelve asignatura que hay a primera hora.

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un dia y te  diremos que materia tenes ");

        String diaSemana = scanner.next();

        switch (diaSemana){
            case "lunes ":
            case "martes":
                System.out.print("Informaticca");
                break;
            case "miercoles":
            case "jueves":
                System.out.print("Computacion");
                break;
            case "viernes":
            case "Sabaso":
                System.out.print("ir a antares ");
                break;
            default:
                System.out.print("Dias de semana no es un tarot ");
        }

        scanner.close();

    }
}