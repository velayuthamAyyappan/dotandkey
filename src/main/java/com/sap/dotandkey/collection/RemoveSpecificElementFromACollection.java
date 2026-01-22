package com.sap.dotandkey.collection;

import java.util.ArrayList;
import java.util.List;

public class RemoveSpecificElementFromACollection {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(56);
        list1.add(23);
        list1.add(12);

        List<Integer> list2 = new ArrayList<>();

        //removing by list methods
        Object remove = list1.remove(1);
        System.out.println(remove);

        //removing by logic
        for(Integer value:list1){
            if(!list1.contains(23)){
                list2.add(value);
            }
        }
        System.out.println("After removing element from list "+list2);

        //size of a collection
        int size = list1.size();
        System.out.println("Size of the list "+size);
    }
}
