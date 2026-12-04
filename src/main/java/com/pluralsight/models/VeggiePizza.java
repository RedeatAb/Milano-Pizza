package com.pluralsight.models;

// Signature pizza: a Pizza that comes with its toppings already on
public class VeggiePizza extends Pizza {

    public VeggiePizza() {
        super(8, "regular");
        addTopping(new RegularTopping("bell peppers", false));
        addTopping(new RegularTopping("spinach", false));
        addTopping(new RegularTopping("olives", false));
        addTopping(new RegularTopping("onions", false));
        addTopping(new Sauce("marinara", false));
        addTopping(new Cheese("mozzarella", false));
    }

    @Override
    public String getSummary() {
        return "Veggie: " + super.getSummary();
    }
}