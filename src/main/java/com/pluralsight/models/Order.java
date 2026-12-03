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
        // for every priceable object in this stream  call its getPrice method
        // return it
        return getItems().stream().mapToDouble(Priceable::getPrice).sum();
    }
}


