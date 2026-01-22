package com.sap.dotandkey.number;

public class Fibonnaci {
    public static void main(String[] args) {
        int a = 0, b = 1;
        int count = 10;
        int sum = 0;
        System.out.println(a + "\n" + b);
        while (count > 0) {
            sum = a + b;
            a = b;
            b = sum;
            System.out.println(sum);
            count--;
        }
    }
}