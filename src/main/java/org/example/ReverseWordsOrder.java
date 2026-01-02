package org.example;

public class ReverseWordsOrder {
    public static void main(String[] args) {
        String str = "My name is danish";
        String reversed = " ";
        String[] words = str.split(" ");
        for (int i = words.length - 1; i >= 0; i--) {
            reversed = reversed + words[i] + " ";
        }
        System.out.println(reversed);
    }
}
