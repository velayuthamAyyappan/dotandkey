package com.sap.dotandkey.AdapterPattern;

public class AdapterMainDemoClass {
    public static void main(String[] args) {

        SDCamera sd = new SDCamera();

        LaptopUSB lap = new CardReaderAdapter(sd);

          LaptopClientClass clientClass = new LaptopClientClass();

          clientClass.connectUSP(lap);
    }
}
