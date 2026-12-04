
package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.util.ReceiptWriter;

    // The Checkout screen: shows the order, then Confirm or Cancel
    public class CheckoutScreen {

        // Returns true when the order is finished (confirmed or cancelled),
        // false when the customer needs to go back and add something
        public boolean checkout(Order order) {
            // spec rule: 0 pizzas is only OK with a drink or garlic knots
            if (!order.isValid()) {
                System.out.println("\nYour order is empty. Add a pizza, a drink or garlic knots before checking out.");
                return false;
            }

            System.out.println("\n============ CHECKOUT ============");
            System.out.print(order.getSummary());
            System.out.println("==================================");
            System.out.println("1) Confirm");
            System.out.println("0) Cancel");

            while (true) {
                int choice = InputHelper.readInt("Choose an option: ");

                if (choice == 1) {
                    String fileName = ReceiptWriter.saveReceipt(order);
                    if (fileName != null) {
                        System.out.println("Order confirmed! Receipt saved as " + fileName);
                    }
                    return true;
                } else if (choice == 0) {
                    System.out.println("Order cancelled.");
                    return true;
                } else {
                    System.out.println("Invalid option, please choose 1 or 0.");
                }
            }
        }
    }

