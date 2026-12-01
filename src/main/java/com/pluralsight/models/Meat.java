package com.pluralsight.models;

public class Meat extends Topping {

    public Meat(String name , boolean extra){
        //handing parent class name and extra
        super(name , extra);
    }
    // parent class method for meat price
    @Override
    //get price gets the size and returns the size
    //if more extra topping is selcted adds on to price
    public double getPrice(int size){
        double price = 0;
        if(size ==8) {
            price = 1.00;
            if (isExtra())
                price += 0.50;
        }
        else if (size== 12){
            price = 2.00;
            if (isExtra())
                price += 1.00;
        }
        else if (size== 16){
            price = 3.00;
            if (isExtra())
                price += 1.50;
    }
        return price;
    }
}
