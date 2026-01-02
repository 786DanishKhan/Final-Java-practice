package org.example;

import java.util.HashMap;

public class CharOccurance {
    public static void main(String[] args) {
        String str = "automation";
        HashMap<Character, Integer> count = new HashMap<>();
        for (char c : str.toCharArray()) {
            if (count.containsKey(c)) {
                count.put(c, count.get(c) + 1);
            } else {
                count.put(c, 1);
            }
        }
        System.out.println(count);
    }
}
