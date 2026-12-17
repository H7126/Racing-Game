package com.racinggame;

public abstract class Vehicle {

    private String name;
    private double maxSpeed;
    private double acceleration;
    private double handling;
    private double speed;
    private double boostTime;
    private double oilSpillTime;

    public Vehicle(String name, double maxSpeed, double acceleration, double handling) {
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.speed = 0;
        this.boostTime = 0;
        this.oilSpillTime = 0;
    }

    public String getName() { return name; }
  
    public double getMaxSpeed() { return maxSpeed; }

    public double getAcceleration() { return acceleration; }

    public double getHandling() { return handling; }

    public double getSpeed() { return speed; }

    public void accelerate(double deltaTime) {

        double limit = maxSpeed;

        if (boostTime > 0) {
            limit = maxSpeed * 1.5;
        }

        speed += acceleration * deltaTime;

        if (speed > limit) {
            speed = limit;
        }
    }

    public void brake(double deltaTime) {

        speed -= acceleration * 2 * deltaTime;

        if (speed < 0) {
            speed = -20;
        }
    }

    public void slowDown(double amount) {

        speed -= amount;

        if (speed < 0) {
            speed = 0;
        }
    }

    public void activateBoost() {
        
        boostTime = 2;

        double boostSpeed = maxSpeed * 1.3;

        if (speed < boostSpeed) {
            speed = boostSpeed;
        }
    }
    
    public void activateOilSpill() { oilSpillTime = 1; }

    public boolean isSlipping() { return oilSpillTime > 0; }

    public void update(double deltaTime) {
        if (boostTime > 0) {
            boostTime -= deltaTime;
            
            if (boostTime < 0) {
                boostTime = 0;
            }
        }

        if (oilSpillTime > 0) {
            oilSpillTime -= deltaTime;

            if (oilSpillTime < 0) {
                oilSpillTime = 0;
            }
        }

        if (speed > maxSpeed && boostTime == 0) {
            speed = maxSpeed;
        }
    }

    public void resetSpeed() {
        speed = 0;
        boostTime = 0;
        oilSpillTime = 0;
    }
    
    public abstract void onCollision();
}