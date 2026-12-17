package com.racinggame;

public class Boost extends TrackObject {

    public Boost(double x, double y) {
        super(x, y);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.activateBoost();
    }
}