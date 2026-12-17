
package com.racinggame;

public class SportsCar extends Vehicle {

    public SportsCar() {
        super("Sports Car", 280, 20, 10);
    }

    @Override
    public void onCollision() {
        slowDown(35);
    }
}
