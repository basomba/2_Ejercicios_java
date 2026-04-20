package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){


        Scanner scanner = new Scanner(System.in);
        System.out.println("Cuestionario de capitales:");


        System.out.print("1. Cual es la capital de Francia ");
        System.out.print("a:bsas ");
        System.out.print("b:rio ");
        System.out.print("c: paris ");
        String respuesta1 = scanner.nextLine().trim().toLowerCase();

        if (respuesta1.equals("c")){
            System.out.print("Respuesta correcta paris c ");
        }else {
            System.out.print("Error respuesta incorrecta ");
        }
        System.out.println("\n");


        System.out.print("2. Cual es la capital de argentina ");
        System.out.print("a:bsas ");
        System.out.print("b:villa gessel ");
        System.out.print("c: new york ");
        String respuesta2 = scanner.nextLine().trim().toLowerCase();

        if (respuesta2.equals("a")){
            System.out.print("Respuesta correcta bsas a ");
        }else {
            System.out.print("Error respuesta incorrecta ");
        }
        System.out.println("\n");


        System.out.print("3. Cual es la capital de EEUU ");
        System.out.print("a: colombia ");
        System.out.print("b: punta lara ");
        System.out.print("c: new york "); // Nota: La capital real es Washington D.C., pero mantengo tu lógica de opciones
        String respuesta3 = scanner.nextLine().trim().toLowerCase();
        if (respuesta3.equals("c")){
            System.out.print("Respuesta correcta c new york ");
        }else{
            System.out.print("Error respuesta incorrecta ");
        }
        System.out.println("\n");


        System.out.print("4. Cual es la capital de España ");
        System.out.print("a: madrid ");
        System.out.print("b: barcelona ");
        System.out.print("c: sevilla ");
        String respuesta4 = scanner.nextLine().trim().toLowerCase();
        if (respuesta4.equals("a")){
            System.out.print("Respuesta correcta a madrid ");
        }else{
            System.out.print("Error respuesta incorrecta ");
        }
        System.out.println("\n");


        System.out.print("5. Cual es la capital de Italia ");
        System.out.print("a: milan ");
        System.out.print("b: roma ");
        System.out.print("c: napoles ");
        String respuesta5 = scanner.nextLine().trim().toLowerCase();
        if (respuesta5.equals("b")){
            System.out.print("Respuesta correcta b roma ");
        }else{
            System.out.print("Error respuesta incorrecta ");
        }
        System.out.println("\n");

    }
}