/*
package org.example;

import java.util.HashMap;

public class FindMajorityElement {
    public static void main(String[] args) {
        int[] arr = {3, 3, 4, 2, 3, 3, 5};
        FindMajorityElement obj = new FindMajorityElement();
        int Find = obj.findMajorityElement(arr);
        System.out.println(Find);
    }

    public int findMajorityElement(int[] arr) {
        int frequency = arr.length / 2;
        HashMap<Integer, Integer> find = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (find.containsKey(arr[i])) {
                find.put(arr[i], find.get(arr[i]) + 1);
            } else {
                find.put(arr[i], 1);
            }
        }
        for (int i : find.keySet()) {
            if (find.get(i) > frequency) {
                System.out.println(i);
            }
        }
        return arr;
    }
}
*/
