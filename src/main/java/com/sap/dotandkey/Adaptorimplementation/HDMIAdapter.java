package com.sap.dotandkey.Adaptorimplementation;

public class HDMIAdapter implements Display {

    private Laptop laptop;


    public HDMIAdapter()
    {
        this.laptop=new Laptop();
    }


    @Override
    public void displaycode() {
        laptop.lapcode();
    }
}
