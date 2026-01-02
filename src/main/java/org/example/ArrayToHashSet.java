package org.example;

import java.util.HashSet;

public class ArrayToHashSet {
    public static void main(String[] args) {
        int[] arr = {17, 35, 27, 45, 27};
        HashSet<Integer> number = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            number.add(arr[i] + 1);
        }
        System.out.println(number);
    }
}
