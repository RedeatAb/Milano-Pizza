package com.pluralsight.ui;
//importing all the models

import com.pluralsight.models.*;

import java.util.Scanner;

public class UserInterface {
    // creating refrence variables
    private Scanner userScanner = new Scanner(System.in);
    private Order UserOrder;

    //creating the HomeScreen
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\n================================");
            System.out.println("   Welcome to Milano Pizza  ");
            System.out.println("================================");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    UserOrder = new Order();

                    break;
                case 0:
                    System.out.println("Thanks for visiting PIZZA-licious. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option, please choose 1 or 0.");
            }
        }
    }

    // shows the order screen
    private void showOrderScreen() {
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n---------- YOUR ORDER ----------");
            // goes to check if userorder isempty
            // this means the array list of order class should not be empty
            if (UserOrder.getItems().isEmpty()) {
                System.out.println("(no items yet)");
            } else {
                System.out.print(UserOrder.getSummary());   // newest item is listed last
            }
            System.out.println("--------------------------------");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = readInt("Choose an option: ");
            // based on the choices the switch cases call each methoss
            switch (choice) {
                case 1 -> processAddPizza();
                case 2 -> processAddDrink();
                case 3 -> processAddGarlicKnots();
                case 4 -> ordering = !processCheckout();   // stay on this screen if checkout didn't finish
                case 0 -> {
                    UserOrder = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                }
                default -> System.out.println("Choose a correct option, please choose 0-4.");

            }
        }
    }
    //  methods to be build
    private void processAddPizza() {
        System.out.println("Add Pizza: coming soon");
    }

    private void processAddDrink() {
        System.out.println("Add Drink: coming soon");
    }

    private void processAddGarlicKnots() {
        UserOrder.addItem(new GarlicKnots());
        System.out.println("Garlic knots added!");
    }

    // returns true when the order is finished (confirmed or cancelled)
    private boolean processCheckout() {
        System.out.println("Checkout: coming soon");
        return false;
    }

    // helps take in the input better
    // private method intended to be used only to call in the userInterface class
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input =userScanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = userScanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.println("Please type y or n.");
        }
    }

}


