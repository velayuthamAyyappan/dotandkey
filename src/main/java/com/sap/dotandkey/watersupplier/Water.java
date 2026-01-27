package com.sap.dotandkey.watersupplier;

public class Water {

    private float ppmLevel;
    private boolean potable;

    public Water(float phLevel, boolean potable) {
        this.ppmLevel = phLevel;
        this.potable = potable;
    }

    public float getPhLevel() {
        return ppmLevel;
    }

    public void setPhLevel(float phLevel) {
        this.ppmLevel = phLevel;
    }

    public boolean isPotable() {
        return potable;
    }

    public void setPotable(boolean potable) {
        this.potable = potable;
    }

    @Override
    public String toString() {
        return "Water{" +
                "phLevel=" + ppmLevel +
                ", potable=" + potable +
                '}';
    }
}
