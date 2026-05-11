package com.pluralsight;

public class Moped extends Vehicle {
    private boolean hasBasket;
    private boolean hasHelmet;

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
