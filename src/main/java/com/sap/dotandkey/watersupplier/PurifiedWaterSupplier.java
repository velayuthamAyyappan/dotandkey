package com.sap.dotandkey.watersupplier;

public class PurifiedWaterSupplier implements WaterSupplier{

    private MunicipalWaterSupplier supplier;

    public PurifiedWaterSupplier(MunicipalWaterSupplier supplier){
        this.supplier = supplier;
    }

    @Override
    public Water supply() {
        Water water = supplier.supply();
        return purify(water);
    }

    private Water purify(Water water){
        water.setPhLevel(400.50f);
        water.setPotable(true);

        return water;
    }
}
