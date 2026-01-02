package org.example;

//Prime number is a number that is greater than 1 and divided by 1 or itself only.
public class PrimeNumber {
    public static void main(String[] args) {
        int number = 19;
        boolean isPrime = true;
        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println(number + " is a prime number");
        } else {
            System.out.println(number + " is not a prime number");
        }
    }
}
