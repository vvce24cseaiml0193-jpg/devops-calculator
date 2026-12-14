
package com.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        return a / b;
    }

    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }
}
