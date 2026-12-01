package com.pluralsight.models;

public class Cheese extends Topping{

    public Cheese(String name , boolean extra){
        //handing parent class name and extra
        super(name, extra);
    }
    // parent class method for meat price
    @Override
    //get price gets the size and returns the size
    //if more extra topping is selcted adds on to price
    public double getPrice(int size){
        double price = 0;
        if(size ==8) {
            price = 0.75;
            if (isExtra())
                price += 0.30;
        }
        else if (size== 12){
            price = 1.50;
            if (isExtra())
                price += 0.60;
        }
        else if (size== 16){
            price = 2.25;
            if (isExtra())
                price += 0.90;
        }
        return price;
    }
}
