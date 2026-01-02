package org.example;

import java.util.HashMap;

public class FrequencyCounter {
    public static void main(String[] args) {
        String sentence = "Java is a programming language. Java is widely used.";

        HashMap<String, Integer> count = new HashMap<>();
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (count.containsKey(words[i])) {
                count.put(words[i], count.get(words[i]) + 1);
            } else {
                count.put(words[i], 1);
            }
        }
        System.out.println(count);
    }
}
