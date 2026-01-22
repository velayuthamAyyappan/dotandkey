package com.sap.dotandkey.collection;

import java.util.ArrayList;
import java.util.List;

public class ReplaceAnElementInCollection {
    public static void main(String[] args) {
       List<Character> list1 = new ArrayList<>();
       int index = 2;
       char elementToReplace = 'E';
       list1.add('A');
       list1.add('B');
       list1.add('C');
       list1.add('D');
       list1.set(2,'E');
       System.out.println(list1);
    }
}
