package org.example;

public class SumOfDigit {
    public static void main(String[] args) {
        int sum = 0;
        int number = 123456;

        while (number > 0) {
            int num = number % 10;
            sum = sum + num;
            number = number / 10;
        }
        System.out.println(sum);
    }
}
