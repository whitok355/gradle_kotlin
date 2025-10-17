package org.example;
public class Main {
    public static void main(String[] args) {
        double a = 0;
        double b = 0;
        String operation = "";

        try {
            a = Randomizer.getRandomNumber();
            b = Randomizer.getRandomNumber();
            operation = Randomizer.getRandomOperation();

            Printer.printer(a,b,operation, Calc.calculate(a, b, operation));

        }catch (CustomException e){
            Printer.printer(a,b,operation,e);
        }

    }
}