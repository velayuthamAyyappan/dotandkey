package com.sap.dotandkey.array;

import java.util.Arrays;

public class LargestElementInAnArray {
    public static void main(String[] args) {
        //using in-buit method
        int arr1 [] = new int[5];
        arr1[0] = 3;
        arr1[1] = 34;
        arr1[2] = 76;
        arr1[3] = 45;
        arr1[4] = 56;

        Arrays.sort(arr1);
        int largestElement = arr1[arr1.length-1];
        System.out.println("Largest element is "+largestElement);

        //using max value
        int maxValue = Integer.MIN_VALUE;
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]>maxValue){
                maxValue = arr1[i];
            }
        }
        System.out.println("Max value is "+ maxValue);

        //using logic - bubble sort
        int temp=0;
        for(int i=0;i<arr1.length;i++) {
            for(int j=i+1;j<arr1.length-i;j++ ){
                if(arr1[i]>arr1[j]){
                    temp=arr1[i];
                    arr1[i]=arr1[j];
                    arr1[j]=temp;
                }
            }
            break;
        }
        System.out.println(arr1[arr1.length-1]);
    }
}
