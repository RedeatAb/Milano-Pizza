package com.pluralsight.ui;
//importing all the models

import com.pluralsight.models.*;
import java.util.ArrayList;
import static com.pluralsight.ui.Colors.*;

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
            boxTop("Benvenuti! What would you like to do?");
            boxOption(1, "Let's Order!  " + GRAY + "· Nuovo ordine" + RESET);
            boxOption(0, "Exit       " + GRAY + "· Esci" + RESET);
            boxBottom();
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

    // added Italian flag colors (from the Colors class)
    private void printBanner() {
        // the Italian flag: 18 green, 18 white and 18 red blocks
        String flag = GREEN + "█".repeat(18) + WHITE + "█".repeat(18) + RED + "█".repeat(18) + RESET;

        // "Milano Pizza" in ASCII art (\\ prints one backslash)
        System.out.println();
        System.out.println(flag);
        System.out.println(BOLD + GREEN + " __  __ _ _                     ____  _              " + RESET);
        System.out.println(BOLD + GREEN + "|  \\/  (_) | __ _ _ __   ___   |  _ \\(_)__________ _ " + RESET);
        System.out.println(BOLD + WHITE + "| |\\/| | | |/ _` | '_ \\ / _ \\  | |_) | |_  /_  / _` |" + RESET);
        System.out.println(BOLD + WHITE + "| |  | | | | (_| | | | | (_) | |  __/| |/ / / / (_| |" + RESET);
        System.out.println(BOLD + RED   + "|_|  |_|_|_|\\__,_|_| |_|\\___/  |_|   |_/___/___\\__,_|" + RESET);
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
            boxTop("What's next? · Cosa desideri?");
            boxOption(1, "Add Pizza          " + GRAY + "· Aggiungi una pizza" + RESET);
            boxOption(2, "Add Drink          " + GRAY + "· Aggiungi una bevanda" + RESET);
            boxOption(3, "Add Garlic Knots   " + GRAY + "· Nodini all'aglio" + RESET);
            boxOption(4, "Checkout           " + GRAY + "· Il conto" + RESET);
            boxOption(0, "Cancel Order       " + GRAY + "· Annulla l'ordine" + RESET);
            boxBottom();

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
    // shows every item in the order (newest last) and the running total
    private void printCurrentOrder() {
        // header in Italian flag colors: green line, white title, red line
        System.out.println();
        System.out.println(GREEN + "═══════" + RESET + BOLD + WHITE + " IL TUO ORDINE · Your Order " + RESET + RED + "═══════" + RESET);

        if (userOrder.getItems().isEmpty()) {
            System.out.println(GRAY + "   (Il tuo ordine è vuoto. Let's add something buono!)" + RESET);
        } else {
            System.out.print(userOrder.getSummary());
        }
        System.out.println(GRAY + "─".repeat(46) + RESET);
    }

    // ===== CHECKOUT =====
    // returns true when the order is finished (confirmed or cancelled)
    private boolean processCheckout() {
        boolean finished = checkoutScreen.checkout(userOrder);
        if (finished) {
            userOrder = null;   // order is done, clear the cart
        }
        return finished;
    }

    // ===== LITTLE HELPERS FOR PRINTING =====
    // one menu line: gold number, English option, then the Italian in gray
    // %-20s pads the English text to 20 characters so the Italian lines up in a column
    private void printOption(int number, String english, String italian) {
        System.out.println(YELLOW + " " + number + ") " + RESET
                + String.format("%-20s", english) + GRAY + " · " + italian + RESET);
    }

    // good news in green with a check mark
    private void success(String message) {
        System.out.println(GREEN + "✔ " + message + RESET);
    }

    // problems and cancels in red with a cross
    private void error(String message) {
        System.out.println(RED + "✘ " + message + RESET);
    }
}


