package com.pluralsight.ui;

import com.pluralsight.models.GarlicKnots;

import java.util.ArrayList;

// The Add Garlic Knots screen: asks how many and returns that many orders
public class GarlicKnotsScreen {

    public ArrayList<GarlicKnots> buildGarlicKnots() {
        System.out.println("\n========== ADD GARLIC KNOTS ==========");
        System.out.println("Garlic Knots: $1.50 per order");

        int quantity = InputHelper.readInt("How many orders? (0 to go back): ");
        while (quantity < 0 || quantity > 10) {
            System.out.println("Please enter a number from 0 to 10.");
            quantity = InputHelper.readInt("How many orders? (0 to go back): ");
        }

        ArrayList<GarlicKnots> knots = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            knots.add(new GarlicKnots());
        }
        return knots;
    }
}

