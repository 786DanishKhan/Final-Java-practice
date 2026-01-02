package org.example;

import java.util.ArrayList;
import java.util.HashMap;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 1, 5};
        ArrayList<Integer> duplicate = new ArrayList<>();
        HashMap<Integer, Integer> sameNumber = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (sameNumber.containsKey(arr[i])) {
                sameNumber.put(arr[i], sameNumber.get(arr[i]) + 1);
            } else {
                sameNumber.put(arr[i], 1);
            }
        }
        System.out.println(sameNumber);
        for (int i : sameNumber.keySet()) {
            if (sameNumber.get(i) > 1) {
                duplicate.add(i);
            }
        }
        System.out.println(duplicate);
    }
}
