package com.sap.dotandkey.string;

public class PalindromeOfAString {
    public static void main(String[] args) {
        String str1 = "sts";
        String lowerCase = str1.toLowerCase();
        boolean isPalindrome = true;

        for(int i=0;i<str1.length()/2;i++){
            if (lowerCase.charAt(i) != lowerCase.charAt(str1.length()-1-i)){
                isPalindrome = false;
                break;
            }
        }
        System.out.println("Given string is "+ (isPalindrome?"Palindrome":"Not Palindrome"));
    }
}
