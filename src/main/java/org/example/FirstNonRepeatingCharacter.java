/*
package org.example;

import java.util.HashMap;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String a = "swiss";
        FirstNonRepeatingCharacter obj = new FirstNonRepeatingCharacter();
        char uni = obj.firstNonRepeating(a);
        System.out.println(uni);
    }

    public char firstNonRepeating(String a) {
        HashMap<Character, Integer> unique = new HashMap<>();
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            if (unique.containsKey(ch)) {
                unique.put(ch, unique.get(ch) + 1);
            } else {
                unique.put(ch, 1);
            }
        }
        for (int i : unique.keySet()) {
            if (unique.get(i) == 1) {
                System.out.println(i);
            }
        }
    }
}
*/
