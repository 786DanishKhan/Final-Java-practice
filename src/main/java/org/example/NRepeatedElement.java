package org.example;

public class NRepeatedElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3};
        int n = arr.length;
        int element = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    element = arr[i];
                }
            }
        }
        System.out.println("The element repeated N times is: " + element);
    }
}
