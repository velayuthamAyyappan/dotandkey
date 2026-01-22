package com.sap.dotandkey.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CheckTwoArraysContainsSameElements {
    public static void main(String[] args) {
        int [] arr1 = {2,5,7,7,4};
        int [] arr2 = {2,5,7,7,4};
        boolean arraysAreEqual = true;
        //by using Arrays.equals method
//        boolean equals = Arrays.equals(arr1, arr2);
//        System.out.println("Arrays are "+ (equals?"equal":"Not equal"));

        //by using sort and compare two arrays logic
//       Arrays.sort(arr1);
//       Arrays.sort(arr2);
//       for(int i=0,j=0;i<arr1.length;i++,j++){
//           if (arr1[i] != arr2[j]){
//               arraysAreEqual = false;
//           }
//       }
//        System.out.println("Arrays are "+ (arraysAreEqual?"Equal":"Not equal"));
        List<Integer> list = Arrays.stream(arr1).boxed().toList();
        List<Integer> list1 = Arrays.stream(arr2).boxed().toList();

        boolean b = list.equals(list1);
        System.out.println(b?"Equal":"Not Equal");
    }
}
