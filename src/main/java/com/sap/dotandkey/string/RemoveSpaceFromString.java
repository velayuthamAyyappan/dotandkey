package com.sap.dotandkey.string;

public class RemoveSpaceFromString {
    public static void main(String[] args) {
        String str1 = "Has a word";
        StringBuilder stringBuilder = new StringBuilder();
        String [] splittedString = str1.split(" ");
        for(String word:splittedString){
            stringBuilder.append(word);
        }
        System.out.println("The string without space is "+stringBuilder);
    }
}
