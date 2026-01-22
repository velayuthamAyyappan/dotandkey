package com.sap.dotandkey.collection;

import java.util.Collections;
import java.util.List;

public class CompareElementsInACollection {
    public static void main(String[] args) {
        //calculate the min and max values in a collection
        List<Integer> list1 = List.of(3,5,1);
        Integer max = Collections.max(list1);
        Integer min = Collections.min(list1);
        System.out.println("Maximum element of the collection is "+max);
        System.out.println("Maximum element of the collection is "+min);
    }
}
