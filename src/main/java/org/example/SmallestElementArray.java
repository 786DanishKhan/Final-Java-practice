package org.example;

public class SmallestElementArray {
    public static void main(String[] args) {
        int[] arr = {1, 8, 7, 55, 90};
        int smallest = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }
}
