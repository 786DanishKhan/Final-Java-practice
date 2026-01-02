package org.example;

import java.util.HashMap;

public class DifferenceBetweenTwoString {
    public static void main(String[] args) {
        String s = "abcd";
        String t = "abcde";
        DifferenceBetweenTwoString obj = new DifferenceBetweenTwoString();
        char extraChar = obj.findExtraChar(s, t);
        System.out.println(extraChar);

    }

    public char findExtraChar(String s, String t) {
        HashMap<Character, Integer> extra = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (extra.containsKey(ch)) {
                extra.put(ch, extra.get(ch) + 1);
            } else {
                extra.put(ch, 1);
            }
        }

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (!extra.containsKey(ch) || extra.get(ch) == 0) {
                return ch;
            }
            extra.put(ch, extra.get(ch) - 1);
        }
        return 0;
    }
}
