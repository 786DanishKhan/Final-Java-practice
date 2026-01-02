package org.example;

public class JavaIfElse {
    public static void main(String[] args) {
        int n = 10;
        int m = 20;
        String c = compareNM(n, m);
        System.out.println(c);
    }

    public static String compareNM(int n, int m) {
        // code here
        if (n < m) {
            return n + " is lesser than" + m;
        } else if (n == m) {
            return n + " is equal than " + m;
        } else {
            return n + " is greater than " + m;
        }
    }
}
