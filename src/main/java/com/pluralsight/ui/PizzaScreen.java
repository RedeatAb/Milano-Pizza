package com.pluralsight.ui;
import com.pluralsight.models.*;

// The Add Pizza screen: asks every question and returns the finished pizza
public class PizzaScreen {
    public Pizza buildPizza() {
        System.out.println("\n========== BUILD YOUR PIZZA ==========");

        // 1. crust
        int crustChoice = InputHelper.chooseOption("Select your crust:", Menu.CRUSTS, false);
        String crust = Menu.CRUSTS[crustChoice - 1];
        // 2. size
        int sizeChoice = InputHelper.chooseOption("Pizza size:", Menu.SIZE_NAMES, false);
        int size = Menu.SIZES[sizeChoice - 1];

        Pizza pizza = new Pizza(size, crust);

}
