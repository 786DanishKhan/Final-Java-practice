package org.example;

public class Calculator {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        System.out.println(add(a, b));
        System.out.println(subtract(a, b));
        System.out.println(multiply(a, b));
        System.out.println(mod(a, b));
        System.out.println(divide(a, b));
    }

    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    static int mod(int a, int b) {
        return a % b;
    }

    static int divide(int a, int b) {
        return a / b;
    }
}
