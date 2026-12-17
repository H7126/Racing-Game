package com.racinggame;

public class OilSpill extends TrackObject {

    public OilSpill(double x, double y) { super(x, y); }

    @Override
    public void applyEffect(Vehicle vehicle) {

        vehicle.slowDown(15);

        vehicle.activateOilSpill();
    }
}