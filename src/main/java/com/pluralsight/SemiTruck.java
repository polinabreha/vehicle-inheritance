package com.pluralsight;

public class SemiTruck extends Vehicle {
    private double weightLoad;
    private String trailerType;

    public SemiTruck(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, int wheels, int speed, boolean hasLights, double weightLoad, String trailerType) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, wheels, speed, hasLights);
        this.weightLoad = weightLoad;
        this.trailerType = trailerType;
    }

    public double getWeightLoad() {
        return weightLoad;
    }

    public void setWeightLoad(double weightLoad) {
        this.weightLoad = weightLoad;
    }

    public String getTrailerType() {
        return trailerType;
    }

    public void setTrailerType(String trailerType) {
        this.trailerType = trailerType;
    }

    public String getDescription() {
        return "The Semi truck is " + getColor() + ". The weight load is " + getWeightLoad() + ". Trailer type is " + getTrailerType();
    }

}
