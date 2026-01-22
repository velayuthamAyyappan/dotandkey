package com.sap.dotandkey.array;

import java.util.Arrays;

public class MoveAllZerosToEndWithoutOrderChange {
    public static void main(String[] args) {
        int [] arr1 = {4,6,0,2,1};
        int index = 0;

        //by using the same array
        for(int i=0;i< arr1.length;i++){
            if(arr1[i] != 0){
               arr1[index++] = arr1[i];
               System.out.println(arr1[i]);
            }
        }

        while(index<arr1.length){
            arr1[index++] = 0;
        }

        System.out.println("Final result array "+Arrays.toString(arr1));

        //by using a new array
//        int [] arr2 = new int[arr1.length];
//        for(int i=0,j=0;i<=arr1.length-1;i++){
//            if(arr1[i] != 0){
//                arr2[j++] = arr1[i];
//            }
//            System.out.println(arr2[i]);
//        }
//        System.out.println(Arrays.toString(arr2));
    }
}
