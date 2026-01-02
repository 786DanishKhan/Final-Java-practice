package org.example;

import java.util.ArrayList;
import java.util.HashMap;

public class CommonElementFinder {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] arr1 = {4, 5, 6, 7, 8};

        HashMap<Integer, Integer> element = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (element.containsKey(arr[i])) {
                element.put(arr[i], element.get(arr[i]) + 1);
            } else {
                element.put(arr[i], 1);
            }
        }
        ArrayList<Integer> commonElement = new ArrayList<>();
        for (int i = 0; i < arr1.length; i++) {
            if (element.containsKey(arr1[i]) && element.get(arr1[i]) > 0) {
                commonElement.add(arr1[i]);
            }
        }
        System.out.println("common element are:" + commonElement);
    }
}
