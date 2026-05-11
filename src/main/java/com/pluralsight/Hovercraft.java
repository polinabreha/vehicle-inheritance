package com.pluralsight;

public class Hovercraft extends Vehicle {
    private boolean isGliding;

    public Hovercraft(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, int wheels, int speed, boolean hasLights, boolean isGliding) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, wheels, speed, hasLights);
        this.isGliding = isGliding;
    }

    public boolean isGliding() {
        return isGliding;
    }

    public void setGliding(boolean gliding) {
        isGliding = gliding;
    }

    public String getDescription() {
        return "The Hovercraft is " + getColor() + ". Gliding is " + isGliding() + ".";
    }
}
