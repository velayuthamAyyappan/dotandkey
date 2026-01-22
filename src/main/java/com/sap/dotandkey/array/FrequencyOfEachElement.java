package com.sap.dotandkey.array;

import java.util.*;

public class FrequencyOfEachElement {
    public static void main(String[] args) {
        int[] arr1 = {3, 3, 4, 4, 5, 5, 6};
        Map<Integer,Integer> frequencies = new HashMap<Integer, Integer>();
        List<Integer> list = Arrays.stream(arr1).boxed().toList();
        for (Integer num : list) {
            int frequency = Collections.frequency(list, num);
            frequencies.put(num,frequency);
        }
        System.out.println(frequencies);
        for(Map.Entry entry:frequencies.entrySet()){
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
