package com.pluralsight.models;

public class Drink implements Priceable {
    private String size;
    private String flavor;
    public Drink(String flavor ,String size){
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }



    @Override
    public double getPrice() {
        //returning the price based on the size of the drink
        if(size.equalsIgnoreCase("small")){
            return 2.00; //small
        }
        if(size.equalsIgnoreCase("medium")){
            return 2.50; //medium
        }
        return 3.00; //large
    }
    @Override
    public String getSummary() {
        return String.format("%s %s drink  $%.2f%n", size, flavor, getPrice());
    }
}
