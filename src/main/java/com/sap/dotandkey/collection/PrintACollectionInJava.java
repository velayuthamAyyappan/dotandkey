package com.sap.dotandkey.collection;

import java.util.ArrayList;
import java.util.List;

public class PrintACollectionInJava {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(56);
        list1.add(32);
        list1.add(12);
        System.out.println(list1);
        for(Integer value:list1){
            System.out.println(value);
        }
    }
}
