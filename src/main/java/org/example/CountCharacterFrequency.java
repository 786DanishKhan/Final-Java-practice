package org.example;

import java.util.HashMap;

public class CountCharacterFrequency {
    public static void main(String[] args) {
        String input = "java programming";
        CountCharacterFrequency obj = new CountCharacterFrequency();
        char result = obj.countFrequency(input);
        System.out.println(result);
    }

    public char countFrequency(String input) {
        HashMap<Character, Integer> count = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            char letter = input.charAt(i);
            if (count.containsKey(letter)) {
                count.put(letter, count.get(letter) + 1);
            } else {
                count.put(letter, 1);
            }
        }
        return 0;
    }
}
