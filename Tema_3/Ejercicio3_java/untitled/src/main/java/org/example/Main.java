package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Recibe dos números y los suma, resta, multipica y divide
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese dos numeros y se van a dividir/multiplicar/sumar/restar ");
        int num1 = scanner.nextInt();
        System.out.print("Ingrese el numero dos ");
        int num2 = scanner.nextInt();

        int divicion = num1/num2;
        int multiplicacion = num1*num2;
        int suma = num1+num2;
        int resta = num1-num2;

        System.out.print("La divivion es: " + divicion + " " +"La multiplicacion es " + multiplicacion + " " + "La suma es: " + suma + " " +"La resta es: " + " " +resta);
        scanner.close();
    }
}