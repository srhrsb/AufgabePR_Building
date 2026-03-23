package com.brh;

public class Garage extends Building {
    private boolean hydraulicRamp;

    public Garage(String id, String name, double area, boolean hydraulicRamp) {
        super(id, name, area);
        this.hydraulicRamp = hydraulicRamp;
    }

    public boolean getHydraulicRamp() {
        return hydraulicRamp;
    }

    public void setHydraulicRamp(boolean hydraulicRamp) {
        this.hydraulicRamp = hydraulicRamp;
    }
}
