package com.pluralsight.models;

public class GarlicKnots implements Priceable {
    //constant price variable
    private static final double PRICE = 1.50;
    // price doesnt change stays constant
    @Override
    public  double getPrice(){
        return PRICE;
    }
    //summary gets out price constant
    @Override
    public String getSummary(){
        return String.format("Garlic Knots $%.2f%n" , getPrice());

    }
}
