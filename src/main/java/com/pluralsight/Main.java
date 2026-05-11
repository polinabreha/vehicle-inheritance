package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Moped m1 = new Moped("Red",1,5,5,2, 30,true, true,true);
        m1.getDescription();

        Car c1 = new Car("Blue",4,6,4,4,90, true, "Van", 4);
        c1.getDescription();

        SemiTruck s1 = new SemiTruck("Yellow",2,3,3,4,70,true,300, "big trailer");
        s1.getDescription();

        Hovercraft h1 = new Hovercraft("Navy",4,4,4,0,50,false,true);
       h1.getDescription();

    }
}
