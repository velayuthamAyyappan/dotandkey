package com.sap.dotandkey.watersupplier;

public class WaterDealer {

    public static void main(String[] args) {

        MunicipalWaterSupplier municipalWaterSupplier = new MunicipalWaterSupplier();
        Water municipalWater = municipalWaterSupplier.supply();
        System.out.println("Municipal Water -> " + municipalWater);

        WaterSupplier supplier = new PurifiedWaterSupplier(municipalWaterSupplier);
        Water purifiedWater = supplier.supply();
        System.out.println("Purified Water -> " + purifiedWater);

    }
}
