package com.sap.dotandkey.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseAnArray {
    public static void main(String[] args) {
        int arr3 [] = {4,6,2,8,0};

        //using streams - IntStream
        int[] array1 = IntStream.range(0, arr3.length).map(i -> arr3[arr3.length - 1 - i]).toArray();
        System.out.println("Reversed array using streams - map " + Arrays.toString(array1));

        //using streams - list
        List<Integer> reversed = Arrays.stream(arr3).boxed().toList().reversed();
        Object[] array = reversed.stream().toArray();
        System.out.println("Reversed array using streams - list " + Arrays.toString(array));

        //using temp variable
//        for(int i=0,j=arr3.length-1;i<arr3.length/2;i++,j--){
//           int temp = arr3[i];
//           arr3[i] = arr3 [j];
//           arr3[j] = temp;
//        }
//        System.out.println("Rveresed array "+ Arrays.toString(arr3));

        //without using temp variable
        for(int i=0,j=arr3.length-1;i<arr3.length/2;i++,j--){
            arr3[i] = arr3[i]+arr3[j];
            arr3[j] = arr3[i]-arr3[j];
            arr3[i] = arr3[i]-arr3[j];
        }
        System.out.println("Reverse "+ Arrays.toString(arr3)         );

    }
}
