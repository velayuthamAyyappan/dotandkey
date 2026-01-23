package com.sap.dotandkey.paymentgateway;

public class UPIPaymentImpl implements Payment{

    @Override
    public void processPay() {
        System.out.println("Payment processing via UPI");
    }
}
