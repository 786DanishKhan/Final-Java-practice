package org.example;

public class PairSumFinder {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int targetSum = 8;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == targetSum) {
                    System.out.println("Pair fount :(" + arr[i] + " ," + arr[j] + ")");
                }
            }
        }
    }
}
