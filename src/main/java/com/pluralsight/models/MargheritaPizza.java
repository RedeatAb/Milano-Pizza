package com.pluralsight.models;

// Signature pizza a Pizza that comes with its toppings already on
// It extends Pizza
public class MargheritaPizza extends Pizza {

    public MargheritaPizza() {
        // A Margherita is always a Medium 12  with regular crust because of the instruction
        super(12, "regular");
        // the recipe: these toppings come already on the pizza
        addTopping(new Cheese("mozzarella", false));
        addTopping(new RegularTopping("tomatoes", false));
        addTopping(new RegularTopping("basil", false));
        addTopping(new Sauce("marinara", false));
        addTopping(new Sauce("olive oil", false));
        // Price = $13.50
    }
    // @Override replaces Pizza's getSummary() with our own version
    // super.getSummary() still runs Pizza's version
    @Override
    public String getSummary() {
        return "Margherita: " + super.getSummary();   // reuse Pizza's summary, add the name
    }
}
