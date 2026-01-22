package com.sap.dotandkey.array;

public class SmallestElementInAnArray {
    public static void main(String[] args) {
        int arr2 [] = {4,5,8,2,9};
        int smallestElement= Integer.MAX_VALUE;

        for(int i=0;i<arr2.length;i++){
            if(arr2[i]<smallestElement){
                smallestElement = arr2[i];
            }
        }
        System.out.println("Smallest elemet is "+smallestElement);
    }
}
