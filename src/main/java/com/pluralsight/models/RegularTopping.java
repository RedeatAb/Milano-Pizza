package com.pluralsight.models;

// parent class that contains sauce nad sides
public class RegularTopping extends Topping {
    public RegularTopping(String name , boolean extra){
        super(name , extra);
    }

    @Override
    //get price method returning 0 with no charge
    // includes sauce and side with no charge
    public double getPrice(int size){
        return 0.00;
    }
}
