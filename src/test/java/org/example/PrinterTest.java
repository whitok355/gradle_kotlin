package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.assertj.core.api.Assertions.assertThat;

public class PrinterTest {

    @Test
    @DisplayName("Проверка выведенного сообщения при успешном вычисление")
    public void checkPrintMsg(){
        double a = 2.00;
        double b = 3.00;
        double currentRes = a+b;
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("Результат сложения двух чисел ")
                .append(a)
                .append(" и ")
                .append(b)
                .append(" получен результат ")
                .append(currentRes);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        System.setOut(new PrintStream(byteArrayOutputStream));

        Printer.printer(a,b, "+", String.valueOf(currentRes));

        String msg = byteArrayOutputStream.toString().trim();
        assertThat(msg).isEqualTo(stringBuilder.toString());
    }
}
