/*
package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class IntersectionOfTwoArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 4, 5};
        IntersectionOfTwoArray obj = new IntersectionOfTwoArray();
        int result = obj.intersectionArray(arr1, arr2);
        System.out.println(result);

    }

    public int intersectionArray(int[] arr1, int[] arr2) {
        HashMap<Integer, Integer> numberCount = new HashMap<>();
        for (int i = 0; i < arr1.length; i++) {
            if (numberCount.containsKey(arr1[i])) {
                numberCount.put(arr1[i], numberCount.get(arr1[i]) + 1);
            } else {
                numberCount.put(arr1[i], 1);
            }
        }
        List<Integer> intersection = new ArrayList<>();
        for (int i = 0; i < arr2.length; i++) {
            if (numberCount.containsKey(arr2[i])) {
                if (!intersection.contains(arr2[i])) {
                    intersection.add(arr2[i]);
                }
            }
        }
        System.out.println(intersection);
    }
}
*/
