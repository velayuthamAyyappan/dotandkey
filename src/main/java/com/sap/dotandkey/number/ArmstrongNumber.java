package com.sap.dotandkey.number;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int num = 154;
        int temp = num;
        int length = 0;
        int last = 0;
        double sum = 0;
        while(num>0){
          length++;
          num = num/10;
        }
        num = temp;
        for(int i=0;i<length;i++){
           last = temp%10;
           sum += Math.pow(last,length);
           temp /= 10;
        }
        if(sum==num)
            System.out.println("Number is Armstrong " +num);
        else
            System.out.println("Number is not Armstrong "+num);
    }
}
