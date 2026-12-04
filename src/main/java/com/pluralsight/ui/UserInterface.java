package com.pluralsight.ui;
//importing all the models

import com.pluralsight.models.*;
import java.util.ArrayList;

public class UserInterface {
    // creating refrence variables
    private Order userOrder;
    private PizzaScreen pizzaScreen = new PizzaScreen();
    private DrinkScreen drinkScreen = new DrinkScreen();
    private GarlicKnotsScreen garlicKnotsScreen = new GarlicKnotsScreen();
    private CheckoutScreen checkoutScreen = new CheckoutScreen();


    //creating the HomeScreen
    public void display() {
        boolean running = true;

        while (running) {
            printBanner();
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = InputHelper.readInt("Choose an option: ");

            switch (choice) {
                case 1 -> showOrderScreen();
                case 0 -> running = false;
                default -> System.out.println("Invalid option, please choose 1 or 0.");
            }
        }
        System.out.println("Grazie, for visting Milano Pizza. Ciao!");
    }

        // ===== BANNER (Italian flag colors) =====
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
        userOrder = new Order();
        // every new order starts with an empty cart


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
                    userOrder.addItem(pizzaScreen.buildPizza());
                    System.out.println("Pizza added to your order!");
                }
                case 2 -> {
                    userOrder.addItem(drinkScreen.buildDrink());
                    System.out.println("Drink added to your order!");
                }
                case 3 -> {
                    ArrayList<GarlicKnots> knots = garlicKnotsScreen.buildGarlicKnots();
                    for (GarlicKnots knot : knots) {
                        userOrder.addItem(knot);
                    }
                    if (!knots.isEmpty()) {
                        System.out.println(knots.size() + " order(s) of garlic knots added!");
                    }
                }
                case 4 -> ordering = !processCheckout();   // stay here if checkout didn't finish
                case 0 -> {
                    userOrder = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                }
                default -> System.out.println("Invalid option, please choose 0-4.");
            }
        }
    }

    private void printCurrentOrder() {
        System.out.println("\n---------- YOUR ORDER ----------");
        if (userOrder.getItems().isEmpty()) {
            System.out.println("(no items yet)");
        } else {
            System.out.print(userOrder.getSummary());   // newest item is listed last
        }
        System.out.println("--------------------------------");
    }



// returns true when the order is finished (confirmed or cancelled)
    private boolean processCheckout() {
        boolean finished = checkoutScreen.checkout(userOrder);
        if (finished) {
            userOrder = null;   // order is done, clear the cart
        }
        return finished;


    }
}


