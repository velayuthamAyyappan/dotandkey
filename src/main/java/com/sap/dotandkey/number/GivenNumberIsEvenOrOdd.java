package com.sap.dotandkey.number;

public class GivenNumberIsEvenOrOdd {
    public static void main(String[] args) {
        int num = 88;
        boolean result = true;
        if(num%2==1)
            result = false;
        System.out.println(result?"even":"odd");
    }
}
