package org.example;

public class SumFourDivisors {
    public static void main(String[] args) {
        int[] number = {21, 4, 7};
        int totalSum = 0;
        for (int num : number) {
            int sum = 0;
            int divisorCount = 0;
            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    sum += i;
                    divisorCount++;
                }
                if (divisorCount > 4) {
                    break;
                }
            }
            if (divisorCount == 4) {
                totalSum += sum;
            }
        }
        System.out.println(totalSum);
    }
}
