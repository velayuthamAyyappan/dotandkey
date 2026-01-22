package com.sap.dotandkey.collection;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ReadOnlyCollectionInJava {
    public static void main(String[] args) {
        Set<String> set1 = new HashSet();
        set1.add("tree");
        set1.add("branch");
        set1.add("hikes");
        Set<String> strings = Collections.unmodifiableSet(set1);
        try {
            strings.add("yoke");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
