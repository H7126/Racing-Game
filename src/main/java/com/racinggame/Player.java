
package com.racinggame;

public class Player {

    private String name;
    private Vehicle vehicle;

    private double x;
    private double y;

    private int lapCount;
    private int currentCheckpoint;

    private boolean finished;

    public Player(String name, Vehicle vehicle, double x, double y) {

        this.name = name;
        this.vehicle = vehicle;
        this.x = x;
        this.y = y;

        this.lapCount = 0;
        this.currentCheckpoint = 0;
        this.finished = false;
    }

    public String getName() {
        return name;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getLapCount() {
        return lapCount;
    }

    public int getCurrentCheckpoint() {
        return currentCheckpoint;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void passCheckpoint() {
        currentCheckpoint++;
    }

    public void completeLap(int totalCheckpoints) {
        if (currentCheckpoint == totalCheckpoints) {
            lapCount++;
            currentCheckpoint = 0;
        }
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public void reset() {
        lapCount = 0;
        currentCheckpoint = 0;
        finished = false;
        vehicle.resetSpeed();
    }
}
