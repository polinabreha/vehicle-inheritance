package com.pluralsight;

public class Moped extends Vehicle {
    private boolean hasBasket;
    private boolean hasHelmet;

    public Moped(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, int wheels, int speed, boolean hasLights, boolean hasBasket, boolean hasHelmet) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, wheels, speed, hasLights);
        this.hasBasket = hasBasket;
        this.hasHelmet = hasHelmet;
    }

    public boolean isHasBasket() {
        return hasBasket;
    }

    public void setHasBasket(boolean hasBasket) {
        this.hasBasket = hasBasket;
    }

    public boolean isHasHelmet() {
        return hasHelmet;
    }

    public void setHasHelmet(boolean hasHelmet) {
        this.hasHelmet = hasHelmet;
    }
    public String getDescription() {
        return "The moped is " + getColor() + " and has basket is " +
                isHasBasket() + " and has the helmet is " + isHasHelmet() +
                " speed is " + getSpeed() + " also has " + getWheels() + " wheels";

    }
}
