package com.sap.dotandkey.number;

public class PrintAllOddNumbersBetweenRange {
    public static void main(String[] args) {
        //print all odd numbers between 0 to 100
        for(int i=0;i<=100;i++){
            if(i%2==1){
                System.out.print(i + ",");
            }
        }
    }
}
