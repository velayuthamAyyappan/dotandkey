package com.sap.dotandkey.array;

import java.util.Arrays;

public class SecondLargestElementInAnArray {
    public static void main(String[] args) {
        int arr1[] = {33, 45,67, 78, 12, 67, 33};

        //third largest by stream
        Integer thirdLargestNum = Arrays.stream(arr1).boxed().sorted((a,b)->b-a).skip(2).findFirst().get();
        System.out.println("thirdLargestNum "+thirdLargestNum);

        //second largest by stream
        Integer first = Arrays.stream(arr1).boxed().distinct().sorted((a,b)->b-a).skip(1).findFirst().get();
        System.out.println("Second largest "+ first);

        int max = Integer.MIN_VALUE;
        int secmax = Integer.MIN_VALUE;

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] > max) {
                secmax = max;
                max = arr1[i];
            } else if (arr1[i] > secmax && secmax != max && arr1[i]!=max ) {
                secmax = arr1[i];
            }

        }
        System.out.println(secmax);


    }
}
