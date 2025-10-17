package org.example;

public class Printer {

    public static void printer(double a, double b, String operation, String res){
        StringBuilder stringBuilder = new StringBuilder();

        switch (operation){
            case "+":
                stringBuilder.append("Результат сложения");
                break;
            case"-":
                stringBuilder.append("Результат вычитания");
                break;
            case"*":
                stringBuilder.append("Результат умножения");
                break;
            case"/":
                stringBuilder.append("Результат деления");
                break;
            default: System.out.println("Нет такой операции");
                break;
        }

        stringBuilder.append(" двух чисел ")
            .append(a)
            .append(" и ").append(b)
            .append(" получен результат ")
            .append(res);

        System.out.println(stringBuilder.toString());

    }

    public static void printer(double a, double b, String operation, CustomException e) {
        System.out.println("Ошибка при вычислении " + a + " " + operation + " " + b + ": " + e.getMessage());
    }
}