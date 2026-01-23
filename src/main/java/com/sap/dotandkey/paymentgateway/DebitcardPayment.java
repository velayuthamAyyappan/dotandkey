package com.sap.dotandkey.paymentgateway;

public class DebitcardPayment implements Payment {

    @Override
    public void processPay() {
        System.out.println("this is a payment service done used by the debit card");
        System.out.println("this is done by suresh");
    }
}
