package org.example;

import java.util.Scanner;

//Ingresa un nombre y apellido y muéstralos por consola
public class Main{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa tu nombre ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese tu apellido ");
        String apellido = scanner.nextLine();

        System.out.print("Su nombre es " + nombre + " Su apellido es " + apellido);
    }
}