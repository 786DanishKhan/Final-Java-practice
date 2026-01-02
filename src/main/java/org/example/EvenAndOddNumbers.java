package org.example;

import java.util.ArrayList;

public class EvenAndOddNumbers {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        ArrayList<Integer> evenNumber = new ArrayList<>();
        ArrayList<Integer> oddNumber = new ArrayList<>();
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenNumber.add(num);
            } else {
                oddNumber.add(num);
            }
        }
        System.out.println("Even number:" + evenNumber);
        System.out.println("Odd number:" + oddNumber);
    }
}
