package com.sap.dotandkey.array;

import java.util.Arrays;

public class FindKeyElementInArray {
    public static void main(String[] args) {
        int[] arr3 = {5, 9, 45, 23};
        int key = 3;
        //binary search
        Arrays.sort(arr3);
        int first = 0;
        int last = arr3[arr3.length - 1];
        int middle = arr3.length / 2;
        boolean flag=false;
        while (first <= last) {
            if (key == arr3[middle]) {
                flag=true;
//                System.out.println("Element is present");
                break;
            } else if (key < arr3[middle]) {
                last = middle - 1;
            } else if (key > arr3[middle]) {
                first = middle + 1;
            }
            middle = (first + last) / 2;

        }


        if(flag){
            System.out.println("Element is present");
        }else{
            System.out.println("Not Present");
        }
    }
}
