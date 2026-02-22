package org.example;

import java.util.Scanner;

        //Muestra el horóscopo a partir de una fecha (día y mes)

        //Capricornio. Del 22 de diciembre al 19 de enero
        //Acuario. Del 20 de enero al 18 de febrero
        //Piscis. Del 19 de febrero al 20 de marzo
        // Aries. Del 21 de marzo al 19 de abril
        //Tauro. Del 20 de abril al 20 de mayo
        //Géminis. Del 21 de mayo al 20 de junio
        //Cáncer. Del 21 de junio al 22 de julio
        //Leo. Del 23 de julio al 22 de agosto
        //Virgo. Del 23 de agosto al 22 de septiembre
        //Libra. Del 23 de septiembre al 22 de octubre
        //Escorpio. Del 23 de octubre al 21 de noviembre
        //Sagitario. Del 22 de noviembre al 21 de diciembre


public class Main{
    public static void main(String[]args){
        Scanner scanner  = new Scanner(System.in);
        System.out.print("Ingrese el mes de nacimiento escribiendo de 1 a 12 ");
        int mes = scanner.nextInt();

        System.out.print("Ingrese el dia de nacimiento ");
        int dia = scanner.nextInt();

        String signo  = "";

        switch ( mes ){
            case 1 :
                if (mes == 1){
                    if (dia < 21){
                        System.out.print("Capricornio");
                    }else {
                        System.out.print("Signo es acuario ");
                    }
                }
                break;
            case 2 :
                if (mes == 2 ){
                    if(dia < 19){
                        System.out.print("Signo acuario ");
                    }else {
                        System.out.print("Signo piscis ");
                    }
                    break;
                }
            case 3:
                if (mes == 3){
                    if (dia > 19){
                        System.out.print("signo piscis");
                    }else{
                        System.out.print("signo aries");
                    }
                }


        }
    }

}


