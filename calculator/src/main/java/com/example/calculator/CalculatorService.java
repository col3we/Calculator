package com.example.calculator;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService implements CalculatorServiceInterface {

    public String hello() {
        return "<b>Demo calculator</b>";
    }

    public String error() {
        return "<b>Ошибка</b>";
    }

    public int sumNum(int int1, int int2) {
        return int1 + int2;
    }

    public int minusNum(int int1, int int2) {
        return int1 - int2;
    }


    public int multiplyNum(int int1, int int2) {
        return int1 * int2;
    }

    public int divideNum(int int1, int int2) throws IllegalArgumentException {
        if (int2 == 0) {
            throw new IllegalArgumentException("На 0 нельзя делить");
        }
        return int1 / int2;
    }
}