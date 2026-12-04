package com.pluralsight.models;

// Everything the shop sells, in one place.
// static final = shared constants; change the menu here, not in the screens.
public class Menu {
    public static final String[] CRUSTS = {"thin", "regular", "thick", "cauliflower"};

    public static final String[] SIZE_NAMES = {"Personal 8\"", "Medium 12\"", "Large 16\""};
    public static final int[] SIZES = {8, 12, 16};

    public static final String[] MEATS = {"pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"};
    public static final String[] CHEESES = {"mozzarella", "parmesan", "ricotta", "goat cheese", "feta"};
    public static final String[] REGULAR_TOPPINGS = {"onions", "mushrooms", "bell peppers", "olives",
            "tomatoes", "spinach", "basil", "pineapple", "anchovies"};
    public static final String[] SAUCES = {"marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil"};
    public static final String[] SIDES = {"red pepper", "parmesan"};

    public static final String[] DRINK_SIZES = {"small", "medium", "large"};
    public static final String[] DRINK_FLAVORS = {"cola", "lemonade", "iced tea", "root beer", "water"};
}
