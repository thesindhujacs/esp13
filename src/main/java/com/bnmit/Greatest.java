package com.bnmit;

/**
 * greatest
 */
public class Greatest {
    public static void main(String args[]) {
        System.out.println("Largest: " + findLargest(10, 25, 15));
    }

    public static int findLargest(int a, int b, int c) {
        if (a >= b && a >= c) return a;
        else if (b >= a && b >= c) return b;
        else return c;
    }
}