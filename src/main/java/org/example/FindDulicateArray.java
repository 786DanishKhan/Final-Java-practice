/*
package org.example;

import java.util.HashMap;

public class FindDulicateArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1, 5, 6, 5};
        FindDulicateArray obj = new FindDulicateArray();
        int result = obj.findDulicateArray(arr);
        System.out.println(result);
    }

    public int findDulicateArray(int[] arr) {
        HashMap<Integer, Integer> duplicate = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (duplicate.containsKey(arr[i])) {
                duplicate.put(arr[i], duplicate.get(arr[i]) + 1);
            } else {
                duplicate.put(arr[i], 1);
            }
        }
        System.out.println("Duplicate in the array");
        for (int i : duplicate.keySet()) {
            if (duplicate.get(i) > 1) {
                System.out.println(i + " ");
            }
        }
    }
}
*/
