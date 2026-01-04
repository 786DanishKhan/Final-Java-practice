package org.example;

import java.util.HashMap;
import java.util.HashSet;

public class NRepeatedElement1 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 3};
        int result = nRepeatedElement(nums);
        System.out.println("Repeated Element: " + result);
    }

    public static int nRepeatedElement(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }
        return -1;
    }
}

