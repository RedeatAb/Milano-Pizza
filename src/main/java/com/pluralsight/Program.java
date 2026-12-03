package com.pluralsight;
import com.pluralsight.models.*;
public class Program {
    public static void main(String[] args) {
        //testing the topping feature
        Topping pizza1 = new Meat("Marinara" , false);
        Topping pizza2 = new Meat("Mozzarella" ,true);

        System.out.println(pizza1 + " on 16\": $" + pizza1.getPrice(16));
        System.out.println(pizza2 + " on 12\": $" + pizza2.getPrice(12));
         // testing pizza
        Pizza pizza = new Pizza(12, "thin");
        pizza.addTopping(new Meat("Pepperoni", true));
        pizza.addTopping(new Cheese("Mozzarella", false));
        pizza.addTopping(new RegularTopping("Mushrooms", false));
        pizza.addTopping(new Sauce("Marinara", false));
        pizza.setStuffedCrust(true);

        System.out.println(pizza.getSummary());

    }
}
