package com.pluralsight;

public class Car extends Vehicle {
    private String typeOfCar;
    private int numberOfDoors;

    public Car(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, int wheels, int speed, boolean hasLights, String typeOfCar, int numberOfDoors) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, wheels, speed, hasLights);
        this.typeOfCar = typeOfCar;
        this.numberOfDoors = numberOfDoors;
    }

    public String getTypeOfCar() {
        return typeOfCar;
    }

    public void setTypeOfCar(String typeOfCar) {
        this.typeOfCar = typeOfCar;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public String getDescription() {
        return "The car is " + getColor() + ". Type of car is " + getTypeOfCar() + "." + getNumberOfDoors() + " doors.";
    }
}
