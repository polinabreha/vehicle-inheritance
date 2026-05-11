package com.pluralsight;

public class Hovercraft extends Vehicle {
    private boolean isGliding;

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
