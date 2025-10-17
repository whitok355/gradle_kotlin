package org.example;

import java.text.DecimalFormat;

public class Calc {

    public static String calculate(double a, double b, String operation) throws CustomException {
        double res = 0;

        switch (operation){
            case "+":
                res = a + b;
                break;
            case "-":
                res = a - b;
                break;
            case "*":
                res = a * b;
                break;
            case "/":
                    if(b ==0){
                        throw new CustomException("Невозможно делить на ноль");
                    }
                    res = a / b;
                break;
            default: System.out.println("Нет такой операции");
            break;
        }
        return new DecimalFormat("0.00").format(res);
    }
}
