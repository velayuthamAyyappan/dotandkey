package com.sap.dotandkey.array;

public class FindMissingNumInArray {
    public static void main(String[] args) {
        int arr2 []= {1,2,3,4,6};
        for(int i=0,j=i+1;i< arr2.length-1;i++,j++){
            if(arr2[j]-arr2[i] != 1){
                System.out.println("Missing number is "+ (arr2[i]+1));
            }
        }
    }
}