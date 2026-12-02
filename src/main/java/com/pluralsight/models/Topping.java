package com.pluralsight.models;

public abstract class Topping {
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

    //topping decides its own price
    // abstract method each child that extends this class needs to implement this
    public abstract double getPrice(int size);

    @Override
    public String toString(){
        if(extra){
            return "Extra " + name;
        }
        return name;
    }

}
