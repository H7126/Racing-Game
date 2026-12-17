
package com.racinggame;

public class Truck extends Vehicle {

    public Truck() {
        super("Truck", 150, 8, 4);
    }

    @Override
    public void onCollision() {
        slowDown(10);
    }
}
