package com.pluralsight.ui;
import com.pluralsight.models.*;
import java.util.ArrayList;

// The Add Pizza screen: asks every question and returns the finished pizza
public class PizzaScreen {
    private static final String[] PIZZA_TYPES = {
            "Build your own",
            "Margherita (12\" regular: mozzarella, tomatoes, basil, marinara, olive oil)",
            "Veggie (8\" regular: bell peppers, spinach, olives, onions, marinara, mozzarella)"
    };
    private static final String[] CATEGORIES = {"Meats", "Cheeses", "Other toppings", "Sauces", "Sides"};

    public Pizza buildPizza() {
        System.out.println("\n========== ADD A PIZZA ==========");
        int type = InputHelper.chooseOption("What would you like?", PIZZA_TYPES, false);

        Pizza pizza;
        if (type == 1) {
            pizza = buildCustomPizza();
        } else {
            if (type == 2) {
                pizza = new MargheritaPizza();
            } else {
                pizza = new VeggiePizza();
            }
            customizePizza(pizza);
        }

        // stuffed crust is asked for every pizza
        pizza.setStuffedCrust(InputHelper.readYesNo("Would you like the pizza with stuffed crust?"));

        System.out.println("\nYour pizza:");
        System.out.print(pizza.getSummary());
        return pizza;
    }

    // ===== BUILD YOUR OWN =====
    private Pizza buildCustomPizza() {
        // 1. crust
        int crustChoice = InputHelper.chooseOption("Select your crust:", Menu.CRUSTS, false);
        String crust = Menu.CRUSTS[crustChoice - 1];

        // 2. size
        int sizeChoice = InputHelper.chooseOption("Pizza size:", Menu.SIZE_NAMES, false);
        int size = Menu.SIZES[sizeChoice - 1];

        Pizza pizza = new Pizza(size, crust);

        // 3. toppings, one category at a time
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
    // ===== CUSTOMIZE A SIGNATURE PIZZA =====
    private void customizePizza(Pizza pizza) {
        while (true) {
            System.out.println("\nCurrent pizza:");
            System.out.print(pizza.getSummary());

            String[] options = {"Add toppings", "Remove a topping"};
            int choice = InputHelper.chooseOption("Customize your pizza (0 when done):", options, true);

            if (choice == 0) {
                return;
            } else if (choice == 1) {
                int category = InputHelper.chooseOption("Which kind of topping?", CATEGORIES, false);
                addToppings(pizza, CATEGORIES[category - 1], getOptionsFor(CATEGORIES[category - 1]));
            } else {
                removeTopping(pizza);
            }
        }
    }

    private void removeTopping(Pizza pizza) {
        ArrayList<Topping> toppings = pizza.getToppings();
        if (toppings.isEmpty()) {
            System.out.println("This pizza has no toppings to remove.");
            return;
        }

        // turn the toppings into a menu: "Extra pepperoni", "mozzarella", ...
        String[] names = new String[toppings.size()];
        for (int i = 0; i < toppings.size(); i++) {
            names[i] = toppings.get(i).toString();
        }

        int choice = InputHelper.chooseOption("Remove which topping? (0 to keep them all)", names, true);
        if (choice == 0) {
            return;
        }
        String name = toppings.get(choice - 1).getName();
        pizza.removeTopping(name);
        System.out.println(name + " removed.");
    }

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
