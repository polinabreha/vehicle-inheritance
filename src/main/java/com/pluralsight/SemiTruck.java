package com.pluralsight;

public class SemiTruck extends Vehicle {
    private double weightLoad;
    private String trailerType;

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
