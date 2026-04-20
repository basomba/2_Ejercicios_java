package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Lee un caracter y dibuja el tipo de pirámide seleccionado.
        Scanner scaner = new Scanner(System.in);

        System.out.println("Ingresa un caracter ");
        String car = scaner.nextLine();

        System.out.println("Ingresa 1: piramide para arriba - 2:piramide derecha - 3:piramide izquierda - 4: piramide hacia abajo ");
        int form = scaner.nextInt();

        switch (form){
            case 1 :
                System.out.println("    "+car);
                System.out.println("   "+car +car + car);
                System.out.println("  "+car+ car +car +car+ car );
                System.out.println(" "+car +car +car + car + car + car + car);
                System.out.println(car + car +car + car +   car +   car +    car + car + car );
            case 2:
                System.out.println("    " + car);
                System.out.println("   " + car + " " + car);
                System.out.println("  " + car + " " + car + " " + car);
                System.out.println(" " + car + " " + car + " " + car + " " + car);
                break;
            case 3:
                System.out.println(car);
                System.out.println(car + " " + car);
                System.out.println(car + " " + car + " " + car);
                System.out.println(car + " " + car + " " + car + " " + car);
                break;
            case 4:
                System.out.println(" " + car + " " + car + " " + car + " " + car);
                System.out.println("  " + car + " " + car + " " + car);
                System.out.println("   " + car + " " + car);
                System.out.println("    " + car);
                break;
            default:
                System.out.println("Opción no válida");
        }
        scaner.close();

    }
        
    }
