package com.pluralsight.models;
import java.util.ArrayList;
public class Pizza implements Priceable {
    //defining the data variables
    private int size;
    private String crust;
    private boolean stuffedCrust;
    // creating an arraylist of topping
    // so we can add the different toppings cheese meat ...
    private ArrayList<Topping>toppings ;

    public Pizza(int size , String crust){
        this.size = size;
        this.crust = crust;
        //attrbuites not included in the constructors
        //subject to change with setters
        this.stuffedCrust = false;
        this.toppings = new ArrayList<>();
    }

    //setters for stuffed crust
     public void setStuffedCrust(boolean stuffedCrust){
        this.stuffedCrust = stuffedCrust;
     }
    //method to add the toppings to the arraylist
    public void addTopping(Topping topping){
        toppings.add( topping);
    }
    //method to remove topping
    // by using a lambda expression
    public boolean removeTopping(String name){
        //lambda expression removes every match found
        return toppings.removeIf(topping -> topping.getName().equalsIgnoreCase(name));
    }

}
