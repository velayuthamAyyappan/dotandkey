package com.sap.dotandkey.array;

public class CheckIfArrayIsSorted {
    public static void main(String[] args) {
        int arr1 [] = {4,6,7};
        boolean result = true;

        for(int i=0;i<arr1.length-1;i++){
            if (arr1[i]>arr1[i+1]){
              result = false;
              break;
            }
        }
        System.out.println(result?"Sorted":"Not Sorted");
    }
}
