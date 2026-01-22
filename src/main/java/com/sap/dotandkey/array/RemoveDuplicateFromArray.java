package com.sap.dotandkey.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateFromArray {
    public static void main(String[] args) {
        int arr2 [] = {5,4,3,8,8};
//        Set<Integer> duplicate = Arrays.stream(arr2).boxed().collect(Collectors.toSet());
//        duplicate.stream().forEach(System.out::println);

//        Arrays.stream(arr2).distinct().forEach(System.out::println);

//        int[] arr=Arrays.stream(arr2).distinct().toArray();
//        System.out.println("Removed Duplicate "+ Arrays.toString(arr));
        List<Integer> list = Arrays.stream(arr2).boxed().toList();
        for(int num:arr2) {
            System.out.println(num +"->"+Collections.frequency(list, num));
        }

    }
}
