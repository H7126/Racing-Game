
package com.racinggame;

public abstract class TrackObject {

    private double x;
    private double y;

    public TrackObject(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }

    public double getY() { return y;}

    public abstract void applyEffect(Vehicle vehicle);
}
