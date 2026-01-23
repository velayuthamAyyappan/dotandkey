package com.sap.dotandkey.paymentgateway;

public class CreditCard implements Payment{

    @Override
    public void processPay(){
        System.out.println("hey this is Sneha credit card, the amt paid 1000");
    }
}
