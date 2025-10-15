package se.iths.johan.testar;

import java.util.Arrays;
import java.util.Scanner;

public class Metoder {


    public int[] myIntArray = {1, 6, 3, 8,};
    public String firstname = "Sven";
    public String lastname = "Svensson";
    public double a = 1.2;
    public double b = 4.1;

    public String getFullname(String firstname, String lastname) {


        return (firstname + " " + lastname);
    }

    public void setFullName(String firstname, String lastname) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Skriv in förnamn och efternamn");

        firstname = scanner.nextLine();
        lastname = scanner.nextLine();

        Metoder.firstname = firstname;
        Metoder.lastname = lastname;

        //Ville skriva this.firstname men det gick inte

    }

    public double getMaxDouble(double a, double b) {
        if (a > b)
            return a;

        else {
            return b;
        }
    }

    public void setB(double b) {
        Metoder.b = b;
    }

    public void setA(double a) {
        Metoder.a = a;
    }

    public int getMaxArray(int[] myIntArray) {


        int arraylengt = myIntArray.length;
        for (int i = 0; i < arraylengt; i++) {
            Arrays.sort(myIntArray);
        }
        return (myIntArray[arraylengt - 1]);

    }

    public void setMyIntArray(int[] myIntArray) {
        System.out.println("Skriv in fyra siffror");
        System.out.println("klicka enter efter varje siffra");

        Scanner scanner = new Scanner(System.in);

        myIntArray[0] = scanner.nextInt();
        myIntArray[1] = scanner.nextInt();
        myIntArray[2] = scanner.nextInt();
        myIntArray[3] = scanner.nextInt();
        // Vill göra en for loop så man kan skriva in obegränsat antal värden


    }

}




/*while (true){

        for (int i = 0; i <= 2; i++) {

            String myString = HelloWorld(i);


            System.out.println(myString);
        }

    }

}

public static String HelloWorld(int i){

  String [] myString = {"Hello", "World", "!"};

    return myString[i];    String [] myString = {"Hello", "World", "!"};

    return myString[i];
}




 */

