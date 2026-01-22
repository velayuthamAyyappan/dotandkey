package com.sap.dotandkey.string;

import java.util.HashMap;
import java.util.Map;

public class CheckCountOfDuplicateCharacters {
    public static void main(String[] args) {
        String s = "raining here...";
        Map<Character, Integer> frequencies = new HashMap();
        char[] charArray = s.toCharArray();
        for(Character character:charArray){
            if(frequencies.containsKey(character)){
                frequencies.put(character,frequencies.get(character)+1);
            }else if (!Character.isWhitespace(character)){
                frequencies.put(character,1);
            }
        }
        System.out.println(frequencies);
    }
}
