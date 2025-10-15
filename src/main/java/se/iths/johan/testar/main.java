package se.iths.johan.testar;

import java.util.Arrays;
import java.util.Scanner;

import static se.iths.johan.testar.Greeting.getGreeting;
import static se.iths.johan.testar.Metoder.*;

public class main {


    public static void main(String[] args) {

        int[] minintarray = {1, 3, 5, 6};


        Metoder metoder = new Metoder();


        System.out.println("För att starta G uppgiften skriv 1");
        System.out.println("För att starta VG uppgiften skriv 2");
        Scanner scanner = new Scanner(System.in);

        int svar = scanner.nextInt();

        switch (svar) {

            case 1:

                while (true) {
                    System.out.println(getGreeting());
                }


            case 2:

                System.out.println("detta är våra nuvarande värden. Vill dmetoder firstname, lastnameu ändra ett värde skriv siffran före och klicka enter");
                System.out.println("1.Namn: " + metoder.getFullname("Håkan", "ulfsson"));
                System.out.println("2.Doubles: " + a + " " + b);
                System.out.println("3.Int array: " + Arrays.toString(minintarray));
                System.out.println("4.Vill int ändra något  ");


                int ändra = scanner.nextInt();


                switch (ändra) {

                    case 1:
                        setFullName(firstname, lastname);
                        break;

                    case 2:

                        a = scanner.nextDouble();
                        b = scanner.nextDouble();

                        setA(a);
                        setB(b);

                        break;

                    case 3:
                        setMyIntArray(myIntArray);
                        break;

                    case 4:

                        break;

                }


                // tvingar användare att ändra medan koden körs

                System.out.println("Namn: " + getFullname(firstname, lastname));
                System.out.println("vår double med störst värde är: " + getMaxDouble(a, b));
                System.out.println("Det största värdet i vår int array är: " + getMaxArray(myIntArray));
                break;

            default:
                System.out.println("ogiltigt val ");


        }


    }


}
