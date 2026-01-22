package com.sap.dotandkey.array;

import java.util.Arrays;

public class RotateArrayLeftOrRight {
    public static void main(String[] args) {
        //left rotate by 1
        int [] arr4 = new int []{2,5,7,8,4};
        int temp = arr4[0];

        //by using swap
        for(int i=0;i<arr4.length-1;i++){
            arr4[i] = arr4[i+1];
        }
        arr4[arr4.length-1] = temp;

        System.out.println(Arrays.toString(arr4));
    }
}
