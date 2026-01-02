package org.example;

public class MissingNumberFinder {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 7, 8, 9, 10};
        int n = 10;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : arr) {
            actualSum = actualSum + num;
        }
        int missing = expectedSum - actualSum;
        System.out.println(missing);
    }
}
