package com.pluralsight.ui;
//importing all the models

import com.pluralsight.models.*;
import java.util.ArrayList;

// Runs the Home screen and the Order screen.

public class UserInterface {
    // the customer's current order
    private Order userOrder;
    // one object for each screen
    private PizzaScreen pizzaScreen = new PizzaScreen();
    private DrinkScreen drinkScreen = new DrinkScreen();
    private GarlicKnotsScreen garlicKnotsScreen = new GarlicKnotsScreen();
    private CheckoutScreen checkoutScreen = new CheckoutScreen();


    //creating the HomeScreen
    public void display() {
        // keeps showing the home menu until the user chooses 0 to exit
        boolean running = true;

        while (running) {
            printBanner();
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            // using inputhelper as a method to help combat user entry error
            int choice = InputHelper.readInt("Choose an option: ");

            switch (choice) {
                case 1 -> showOrderScreen();
                case 0 -> running = false;
                default -> System.out.println("Scusi! That's not an option. Please choose 1 or 0.");
            }
        }
        System.out.println("Grazie mille for visiting Milano Pizza! Arrivederci");
    }

        // added italian falg colors
        private void printBanner() {
            String green = "\u001B[32m";
            String white = "\u001B[97m";
            String red = "\u001B[31m";
            String bold = "\u001B[1m";
            String reset = "\u001B[0m";

            String flag = green + "█".repeat(18) + white + "█".repeat(18) + red + "█".repeat(18) + reset;

            System.out.println();
            System.out.println(flag);
            System.out.println(bold + green + " __  __ _ _                     ____  _              " + reset);
            System.out.println(bold + green + "|  \\/  (_) | __ _ _ __   ___   |  _ \\(_)__________ _ " + reset);
            System.out.println(bold + white + "| |\\/| | | |/ _` | '_ \\ / _ \\  | |_) | |_  /_  / _` |" + reset);
            System.out.println(bold + white + "| |  | | | | (_| | | | | (_) | |  __/| |/ / / / (_| |" + reset);
            System.out.println(bold + red   + "|_|  |_|_|_|\\__,_|_| |_|\\___/  |_|   |_/___/___\\__,_|" + reset);
            System.out.println(flag);
            System.out.println("              Benvenuti! Welcome to Milano Pizza");
        }

    // ===== ORDER SCREEN =====
    private void showOrderScreen() {
        // every new order starts with an empty cart
        userOrder = new Order();

        boolean ordering = true;

        while (ordering) {
            printCurrentOrder();
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = InputHelper.readInt("Choose an option: ");

            switch (choice) {
                case 1 -> {
                    // the pizza screen
                    //returns finished pizza
                    userOrder.addItem(pizzaScreen.buildPizza());
                    System.out.println("Perfetto! Your pizza is added to the order");
                }
                case 2 -> {
                    //drink screen takes size and flavor
                    //returns drink
                    userOrder.addItem(drinkScreen.buildDrink());
                    System.out.println("Drink added to your order!");
                }
                case 3 -> {
                    //knots screen
                    //returns list
                    ArrayList<GarlicKnots> knots = garlicKnotsScreen.buildGarlicKnots();
                    for (GarlicKnots knot : knots) {
                        userOrder.addItem(knot);
                    }
                    if (!knots.isEmpty()) {
                        System.out.println("Delizioso! " + knots.size() + " garlic knots added!");
                    }
                }
                // checkout returns true when finished,
                //false if its not finished and stay on this screen
                case 4 -> ordering = !processCheckout();
                case 0 -> {
                    userOrder = null;
                    System.out.println("No problem, your order was cancelled. Ciao!");
                    ordering = false;
                }
                default -> System.out.println("Scusi! That's not an option. Please choose 0-4.");
            }
        }
    }
    // shows every item
    private void printCurrentOrder() {
        System.out.println("\n------ IL TUO ORDINE · Your Order ------");
        if (userOrder.getItems().isEmpty()) {
            System.out.println("(Your order is empty. Let's add something buono!)");
        } else {
            System.out.print(userOrder.getSummary());   // newest item is listed last
        }
        System.out.println("--------------------------------");
    }



// returns true when the order is finished
    private boolean processCheckout() {
        boolean finished = checkoutScreen.checkout(userOrder);
        if (finished) {
            userOrder = null;   // order is done, clear the cart
        }
        return finished;


    }
}


