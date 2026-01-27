package com.sap.dotandkey.AdapterPattern;

public class CardReaderAdapter implements LaptopUSB{


    private SDCamera sdCamera;

    public CardReaderAdapter(SDCamera sdCamera1){
        this.sdCamera = sdCamera1;
    }

    @Override
    public void readUspData() {
        System.out.println(" here happen translation:: ");
        sdCamera.readFromSD();
    }


}
