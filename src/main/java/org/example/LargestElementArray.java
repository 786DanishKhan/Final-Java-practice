package org.example;

public class LargestElementArray {
    public static void main(String[] args) {
        int[] arr = {1, 8, 7, 55, 90};
        int lasgest = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > lasgest) {
                lasgest = arr[i];
            }
        }
        System.out.println(lasgest);
    }
}
