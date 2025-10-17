package org.example;

import java.util.Random;

public class Randomizer {

    public static double getRandomNumber(){
        return Math.round((1 + Math.random() * 9) * 100.0) / 100.0;
    }

    public static String getRandomOperation(){
        String[] operations = {"+", "-", "/", "*"};
        Random random = new Random();
        return operations[random.nextInt(operations.length)];
    }
}
