package com.pluralsight.ui;
import com.pluralsight.models.*;
import java.util.ArrayList;

// Walks the customer through making a pizza
// and hands the finished pizza back to UserInterface to put in the order
public class PizzaScreen {
    // the first question: build your own, or start from one of our signature pizzas
    private static final String[] PIZZA_TYPES = {
            "Build your own",
            "Margherita (12\" regular: mozzarella, tomatoes, basil, marinara, olive oil)",
            "Veggie (8\" regular: bell peppers, spinach, olives, onions, marinara, mozzarella)"
    };
    // the kinds of toppings a customer can add when customizing a signature pizza
    private static final String[] CATEGORIES = {"Meats", "Cheeses", "Other toppings", "Sauces", "Sides"};
    // The only public method
    public Pizza buildPizza() {
        System.out.println("\n========== LA PIZZA==========");
        int type = InputHelper.chooseOption("What would you like?", PIZZA_TYPES, false);

        Pizza pizza;
        if (type == 1) {
            // a fresh pizza, built from scratch
            pizza = buildCustomPizza();
        } else {
            // a signature pizza comes with its toppings already on.
            if (type == 2) {
                pizza = new MargheritaPizza();
            } else {
                pizza = new VeggiePizza();
            }
            customizePizza(pizza);
        }

        // every pizza, custom or signature, gets the stuffed crust question
        pizza.setStuffedCrust(InputHelper.readYesNo("Would you like the pizza with stuffed crust?"));
        // show the customer what they made before adding it to the order
        System.out.println("\nYour pizza:");
        System.out.print(pizza.getSummary());
        return pizza;
    }

    // asks the questions in the same order
    private Pizza buildCustomPizza() {
        // 1. crust
       // menus start at 1, arrays start at 0, so we subtract 1
        int crustChoice = InputHelper.chooseOption("Select your crust:", Menu.CRUSTS, false);
        String crust = Menu.CRUSTS[crustChoice - 1];

        // 2. size
        int sizeChoice = InputHelper.chooseOption("Pizza size:", Menu.SIZE_NAMES, false);
        int size = Menu.SIZES[sizeChoice - 1];

        Pizza pizza = new Pizza(size, crust);

        // Lets the customer pick as many toppings from one group as they like.
        // After each pick we ask "Extra?", then keep going until they choose 0
        addToppings(pizza, "Meats", Menu.MEATS);
        addToppings(pizza, "Cheeses", Menu.CHEESES);
        addToppings(pizza, "Other toppings", Menu.REGULAR_TOPPINGS);
        addToppings(pizza, "Sauces", Menu.SAUCES);
        addToppings(pizza, "Sides", Menu.SIDES);
        return pizza;
    }
    // Lets the user pick as many toppings from one category as they want
    private void addToppings(Pizza pizza, String category, String[] options) {
        while (true) {
            int choice = InputHelper.chooseOption(category + " (choose one at a time, 0 when done):", options, true);
            if (choice == 0) {
                return;   // done with this category
            }

            String name = options[choice - 1];
            boolean extra = InputHelper.readYesNo("Extra " + name + "?");

            Topping topping = createTopping(category, name, extra);
            pizza.addTopping(topping);
            System.out.println(topping + " added.");
        }
    }
    // shows the pizza so far, then lets the customer add or remove toppings until they're happy

    private void customizePizza(Pizza pizza) {
        while (true) {
            System.out.println("\nCurrent pizza:");
            System.out.print(pizza.getSummary());

            String[] options = {"Add toppings", "Remove a topping"};
            int choice = InputHelper.chooseOption("Customize your pizza (0 when done):", options, true);

            if (choice == 0) {
                return;
            } else if (choice == 1) {
                // first ask which group, then show that group's toppings
                int category = InputHelper.chooseOption("Which kind of topping?", CATEGORIES, false);
                addToppings(pizza, CATEGORIES[category - 1], getOptionsFor(CATEGORIES[category - 1]));
            } else {
                removeTopping(pizza);
            }
        }
    }
    // takes one topping off the pizza
    private void removeTopping(Pizza pizza) {
        ArrayList<Topping> toppings = pizza.getToppings();
        if (toppings.isEmpty()) {
            System.out.println("This pizza has no toppings to remove.");
            return;
        }

        // turn the toppings into a menu
        String[] names = new String[toppings.size()];
        for (int i = 0; i < toppings.size(); i++) {
            names[i] = toppings.get(i).toString();
        }
        // changed their mind, keep everything
        int choice = InputHelper.chooseOption("Remove which topping? (0 to keep them all)", names, true);
        if (choice == 0) {
            return;
        }
        String name = toppings.get(choice - 1).getName();
        pizza.removeTopping(name);
        System.out.println(name + " removed.");
    }
    // finds the list of choices for a topping group
    private String[] getOptionsFor(String category) {
        return switch (category) {
            case "Meats" -> Menu.MEATS;
            case "Cheeses" -> Menu.CHEESES;
            case "Sauces" -> Menu.SAUCES;
            case "Sides" -> Menu.SIDES;
            default -> Menu.REGULAR_TOPPINGS;
        };
    }
    // Builds the right kind of Topping for the category
    // Each type knows its own price, so the pizza never has to ask
    private Topping createTopping(String category, String name, boolean extra) {
        return switch (category) {
            case "Meats" -> new Meat(name, extra);
            case "Cheeses" -> new Cheese(name, extra);
            case "Sauces" -> new Sauce(name, extra);
            case "Sides" -> new Side(name, extra);
            default -> new RegularTopping(name, extra);
        };
    }

}
