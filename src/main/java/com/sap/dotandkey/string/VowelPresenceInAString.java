package com.sap.dotandkey.string;

public class VowelPresenceInAString{
    public static void main(String[] args) {
        String value = "tommy";
        boolean vowelPresence = false;
        for(int i=0;i<value.length();i++){
            if(value.charAt(i) == 'a' || value.charAt(i) == 'e' || value.charAt(i) == 'i' ||
            value.charAt(i) == 'o' || value.charAt(i) == 'u'){
                vowelPresence = true;
                break;
            }
        }
        System.out.println("String contains "+ (vowelPresence?"Vowel":"No Vowel"));

        //using matches
        boolean matches = value.toLowerCase().matches(".*[aeiou].*");
        System.out.println("String contains "+(matches?"Vowel":"No Vowel"));
    }
}
