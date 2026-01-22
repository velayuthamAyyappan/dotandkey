package com.sap.dotandkey.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class SortElementsInDescendingOrder {
    public static void main(String[] args) {
        Integer [] arr = {6,2,7,9,4,5};
        Arrays.sort(arr,Collections.reverseOrder());
        System.out.println(Arrays.toString(arr));
    }
}
