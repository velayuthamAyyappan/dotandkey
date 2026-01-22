package com.sap.dotandkey.string;

public class RemoveLeadingAndTrailingSpace {
    public static void main(String[] args) {
        String str1 = "       Has a word            ";
        //by using trim/strip method
        str1 = str1.trim();
        str1 = str1.strip();
        System.out.println(str1);
        //by using strip methods
        String s = str1.stripLeading();
        String s1 = str1.stripTrailing();
    }
}
