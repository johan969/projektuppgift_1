package se.iths.johan.testar;

import java.util.Arrays;

public class Greeting {


    public static String getGreeting() {
        String[] greeting = {"Hello ", "World ", "!"};
        String completegreeting = Arrays.toString(greeting);

        return completegreeting;
    }
}



