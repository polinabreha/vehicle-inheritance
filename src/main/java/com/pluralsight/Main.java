package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Moped m1 = new Moped();
        m1.setColor("Red");
        m1.setNumberOfPassengers(5);
        m1.setHasBasket(true);
        m1.setHasHelmet(true);
        m1.setSpeed(30);
        m1.setWheels(2);
        System.out.println(m1.getDescription());

        Car c1 = new Car();
        c1.setColor("Red");
        c1.setNumberOfPassengers(5);
        c1.setNumberOfDoors(4);
        c1.setTypeOfCar("Van");
        System.out.println(c1.getDescription());

        SemiTruck s1 = new SemiTruck();
        s1.setColor("Red");
        s1.setNumberOfPassengers(5);
        s1.setWeightLoad(2000.00);
        s1.setTrailerType("big trailer");
        System.out.println(s1.getDescription());

        Hovercraft h1 = new Hovercraft();
        h1.setColor("Red");
        h1.setNumberOfPassengers(5);
        h1.setGliding(true);
        System.out.println(h1.getDescription());

    }
}
