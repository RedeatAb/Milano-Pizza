package com.pluralsight.models;

// a Pizza that comes with its toppings already on
// extends pizza
public class VeggiePizza extends Pizza {

    public VeggiePizza() {
        super(8, "regular");
        //  toppings customer can still remove them
        addTopping(new RegularTopping("bell peppers", false));
        addTopping(new RegularTopping("spinach", false));
        addTopping(new RegularTopping("olives", false));
        addTopping(new RegularTopping("onions", false));
        addTopping(new Sauce("marinara", false));
        addTopping(new Cheese("mozzarella", false));
        // Price $9.25
    }

    @Override
    public String getSummary() {
        return "Veggie: " + super.getSummary();
    }
}