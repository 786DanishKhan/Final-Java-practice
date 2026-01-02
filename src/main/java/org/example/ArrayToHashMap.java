package org.example;

import java.util.HashMap;

public class ArrayToHashMap {
    public static void main(String[] args) {
        int[] arr = {17, 45, 45, 26, 28, 26};
        HashMap<Integer, Integer> exist = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (exist.containsKey(arr[i])) {
                exist.put(arr[i], exist.get(arr[i]) + 1);
            } else {
                exist.put(arr[i], 1);
            }
        }
        System.out.println(exist);
    }
}
