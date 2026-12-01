package com.pluralsight.models;

public class RegularTopping extends Topping {
    public RegularTopping(String name , boolean extra){
        super(name , extra);
    }

    @Override
    //get price method returning 0 with no charge
    public double getPrice(int size){
        return 0.00;
    }
}
