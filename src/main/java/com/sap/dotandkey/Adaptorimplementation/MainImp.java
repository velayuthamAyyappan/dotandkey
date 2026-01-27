package com.sap.dotandkey.Adaptorimplementation;

import com.sun.tools.javac.Main;

public class MainImp {

    public static void Clientcode(Display display)
    {
        display.displaycode();
    }

    public static void main(String[] args) {
        HDMIAdapter hdmi =new  HDMIAdapter();
        MainImp.Clientcode(hdmi);
    }
}
