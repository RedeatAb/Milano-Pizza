package com.pluralsight.ui;

import com.pluralsight.models.GarlicKnots;

import java.util.ArrayList;

//asks how many and returns that many orders
public class GarlicKnotsScreen {
    // Returns a list because the customer can order more than one at a time
    public ArrayList<GarlicKnots> buildGarlicKnots() {
        System.out.println("\n========== NODINI ALL'AGLIO · Garlic Knots ==========");
        System.out.println("Garlic Knots: $1.50 per order");
        // ask how many, and keep asking until the number is between 0 and 10
        int quantity = InputHelper.readInt("How many orders? (0 to go back): ");
        while (quantity < 0 || quantity > 10) {
            System.out.println("Scusi! Please enter a number from 0 to 10.");
            quantity = InputHelper.readInt("How many orders? (0 to go back): ");
        }
        // make one GarlicKnots object per order
        // Each one is $1.50, so 3 orders show as 3 lines and add $4.50 to the total

        ArrayList<GarlicKnots> knots = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            knots.add(new GarlicKnots());
        }
        return knots;
    }
}

