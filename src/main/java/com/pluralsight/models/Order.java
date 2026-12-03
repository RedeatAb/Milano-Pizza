package com.pluralsight.models;
//importing the array list and local date and time

import java.time.LocalDateTime;
import java.util.ArrayList;
public class Order {
    //array list that hold pizza drinks and knots togther
    private ArrayList<Priceable> items;
    private LocalDateTime orderTime;

    //constructor for the order
    public Order() {
        this.items = new ArrayList<>();
        this.orderTime = LocalDateTime.now();
    }

    // adding new item to the end of the list
    public void addItem(Priceable item) {
        items.add(item);
    }

    // method to get orderTime
    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public ArrayList<Priceable> getItems() {
        return items;
    }

    public double getTotal() {
        // for every priceable items pizza garlicknots and drink  object in this stream
        // call its getPrice method  return  the price
        // gets the total sum of the items
        return getItems().stream().mapToDouble(Priceable::getPrice).sum();
    }
    // check if the order summary items are pizza
    public boolean hasPizza(){
        for(Priceable item: items){
            // return true if the items is an instance of pizza
            if(item instanceof Pizza){
                return true;
            }
        }
         return false;
    }
    //check if the order items are garlicknots or drinks
    public boolean hasDrinkOrKnots() {
        for (Priceable item : items) {
            //return true if the items is an instance of drink or garlicknots
            if (item instanceof Drink || item instanceof GarlicKnots) {
                return true;
            }
        }
        return false;
    }
        // based on instructions an order with no pizza must at least have drink
        public boolean isValid(){
            return hasPizza() || hasDrinkOrKnots();
        }
        // getting the summary of our order

        public String getSummary(){
        String summary = "";
        int number = 1;
        for (Priceable item : items) {
            summary += number + " . " + item.getSummary();
            number++;
        }
        summary += String.format("%nTOTAL: $%.2f%n", getTotal());

        return summary;

    }

}


