package com.sap.dotandkey.number;

public class ReverseTheGivenNumber {
    public static void main(String[] args) {
        int num = 134;
        int last = 0;
        int res = 0;
        while(num>0){
            last = num%10;
            System.out.println(last);
            res = (res * 10) + last;
            num /= 10;
        }
        System.out.println("Reversed number is "+ res);
    }
}
