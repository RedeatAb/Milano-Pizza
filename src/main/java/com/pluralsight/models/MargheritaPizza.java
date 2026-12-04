package com.pluralsight.models;

// Signature pizza: a Pizza that comes with its toppings already on
public class MargheritaPizza extends Pizza {

    public MargheritaPizza() {
        super(12, "regular");   // Pizza's constructor sets size and crust
        addTopping(new Cheese("mozzarella", false));
        addTopping(new RegularTopping("tomatoes", false));
        addTopping(new RegularTopping("basil", false));
        addTopping(new Sauce("marinara", false));
        addTopping(new Sauce("olive oil", false));
    }

    @Override
    public String getSummary() {
        return "Margherita: " + super.getSummary();   // reuse Pizza's summary, add the name
    }
}
