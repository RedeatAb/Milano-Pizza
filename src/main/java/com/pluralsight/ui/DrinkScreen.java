
package com.pluralsight.ui;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Menu;

    // The Add Drink screen: asks size and flavor and returns the drink
    public class DrinkScreen {

        public Drink buildDrink() {
            System.out.println("\n========== LE BEVANDE · Add a Drink ==========");
           // the prices are shown right in the question so the customer knows before picking
            int sizeChoice = InputHelper.chooseOption("Drink size: (small $2.00, medium $2.50, large $3.00)",
                    Menu.DRINK_SIZES, false);
            String size = Menu.DRINK_SIZES[sizeChoice - 1];
            // 2. flavor: the list lives in Menu, so new flavors only need to be added there
            int flavorChoice = InputHelper.chooseOption("Flavor:", Menu.DRINK_FLAVORS, false);
            String flavor = Menu.DRINK_FLAVORS[flavorChoice - 1];
            // build the drink; Drink works out its own price from the size
            return new Drink(size, flavor);
        }
    }

