package com.sap.dotandkey.AdapterPattern;

public class LaptopClientClass {

    public void connectUSP(LaptopUSB usp){
        System.out.println(" Usp Connect to the lapTop");
        usp.readUspData();
    }
}
