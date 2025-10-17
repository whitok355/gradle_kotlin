package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.text.DecimalFormat;

import static org.junit.jupiter.api.Assertions.*;


public class CalcTest {

  //Positive testcase
  @ParameterizedTest
  @DisplayName("Сложение двух положительных целых чисел")
  @CsvSource({"2.00,3.00", "2.00,2.00", "10.00,20.00"})
    public void checkPlusOperationInteger(double a, double b) throws CustomException {
      String currentRes = new DecimalFormat("0.00").format(a + b);
      String testingRes = Calc.calculate(a,b,"+");

      assertInstanceOf(String.class, testingRes);
      assertEquals(currentRes,testingRes);

  }

  @ParameterizedTest
  @DisplayName("Вычетание двух положительных целых чисел")
  @CsvSource({"5.00,3.00", "10.00,5.00", "20.00, 19.00"})
  public void checkMinusOperationInteger(double a, double b) throws CustomException {
    String currentRes = new DecimalFormat("0.00").format(a-b);
    String testingRes = Calc.calculate(a,b, "-");

    assertInstanceOf(String.class, testingRes);
    assertEquals(currentRes, testingRes);

  }

  @ParameterizedTest
  @DisplayName("Умножение двух положительных целых чисел")
  @CsvSource({"2.00,5.00", "10.00,10.00", "5.00, 2.00"})
  public void checkMultiplicationOperationInteger(double a, double b) throws CustomException{
    String currentRes = new DecimalFormat("0.00").format(a*b);
    String testingRes = Calc.calculate(a,b, "*");

    assertInstanceOf(String.class, testingRes);

    assertEquals(currentRes, testingRes);
  }

  @ParameterizedTest
  @DisplayName("Деление двух положительных целых чисел")
  @CsvSource({"10.00, 5.00", "20.00, 10.00", "100.00, 2.00"})
  public void checkDivisionOperationInteger(double a, double b) throws CustomException{
    String currentRes = new DecimalFormat("0.00").format(a/b);
    String testingRes = Calc.calculate(a,b,"/");

    assertInstanceOf(String.class, testingRes);
    assertEquals(currentRes, testingRes);
  }

  //Negative testcase
  @ParameterizedTest
  @DisplayName("Передается ноль при деление")
  @CsvSource({"10.00, 0.00"})
  public void checkDivisionWithNull(double a, double b){
    assertThrows(CustomException.class, ()->Calc.calculate(a,b, "/"));
  }
}
