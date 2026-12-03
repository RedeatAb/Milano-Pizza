package com.pluralsight.models;

public abstract class Topping {
    // declaring the data variables
    private String name;
    private boolean extra;

    public Topping (String name , boolean extra){
        this.name = name;
        this.extra = extra;

    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    // each topping decides its own price
    // abstract method each child that extends this class needs to implement this
    //returns the price of each topping based on the size of the pizza
    // used to calculate the price of the pizza as well
    public abstract double getPrice(int size);

    @Override
    public String toString(){
        if(extra){
            return "Extra " + name;
        }
        return name;
    }

}
