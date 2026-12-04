package com.pluralsight.models;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Pizza implements Priceable {
    //defining the data variables
    //the size is either 8, 12 or 16
    private int size;
    // crust is either thin, regular, thick or cauliflower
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
    // creating getters

    public int getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }
    //gets the size name determined by the size
    public String getSizeName() {
        if (size == 8) {
            return "Personal 8 inch";
        }
        else if (size == 12) {
            return "Meduim 12 inch";
        }
        else
            return "Large 16 inch";
    }
    // gets the base price determined by the  size of the pizza
    public double getBasePrice(){
        if (size == 8) {
            return 8.50;
        }
        else if (size == 12) {
            return 12.00;
        }
        else
            return 16.50;
    }
    // implementing priceable interface   in our pizza class
    @Override
    public double getPrice(){
        //uses streams to get the topping
        double basePrice = getBasePrice();
        // created a stream from topping array list
        //mapToDouble goes through each topping object and calls its getPrice(size) method and executes the sum
        double toppingPrice = getToppings().stream().mapToDouble(toppings-> toppings.getPrice(size)).sum();
        double total = toppingPrice + basePrice;
        return total;
    }

    // implementing priceable interface in our pizza class
    //creates a totoal summary of the type of pizza we created and the price
    @Override
    public String getSummary (){
        String summary = String.format("%s %s crust pizza %s $%.2f%n",  getSizeName() ,crust , stuffedCrust ? "stuffed crust" : " " ,getPrice());
        // map()takes the stream with data type object and transforms into a string format in which the datatype into three separate strings
        // .collect takes all three strings and combines them into one single string
        summary+=getToppings().stream().map(topping -> String.format( " ~ %-22s $%.2f%n" , topping , topping.getPrice(size))).collect(Collectors.joining());
        return summary;

    }

}
