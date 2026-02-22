package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Calcula el salario semanal de un empleado en base a las horas trabajadas.
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de hs que trabaja por semana ");
        int horas = scanner.nextInt();

        int salario = 48 * horas;

        System.out.print("\"El salario semanal de las horas que ingresaste es: " + salario);

        scanner.close();
    }
}
