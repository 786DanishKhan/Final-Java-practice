package org.example;

import java.util.HashMap;

public class DuplicateFinder {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 7, 8, 8, 2, 1};
        int n = arr.length;
        System.out.println("Duplicate element in the array:");
        HashMap<Integer, Integer> duplicate = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (duplicate.containsKey(arr[i])) {
                duplicate.put(arr[i], duplicate.get(arr[i]) + 1);
            } else {
                duplicate.put(arr[i], 1);
            }
        }

        for (int i : duplicate.keySet()) {
            if (duplicate.get(i) > 1) {
                System.out.println(i + " ");
            }
        }
    }
}
