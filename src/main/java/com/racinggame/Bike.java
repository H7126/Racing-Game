
package com.racinggame;

public class Bike extends Vehicle {

    public Bike() {
        super("Bike", 170, 15, 10);
    }

    @Override
    public void onCollision() {
        slowDown(45);
    }
}
