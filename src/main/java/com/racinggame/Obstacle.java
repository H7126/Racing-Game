
package com.racinggame;

public class Obstacle extends TrackObject {

    public Obstacle(double x, double y) {
        super(x, y);
    }

    @Override
    public void applyEffect(Vehicle vehicle) { vehicle.onCollision(); }
}
