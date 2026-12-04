
package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.util.ReceiptWriter;

// Shows the customer everything they ordered and the total,
// then lets them confirm (we save a receipt) or cancel.
    public class CheckoutScreen {

        // Returns true when the order is finished (confirmed or cancelled),
        // false when the customer needs to go back and add something
        public boolean checkout(Order order) {
            // No pizza is fine but then there has to be a drink or garlic knots.
            if (!order.isValid()) {
                System.out.println("\\nScusi!Your order is empty. Add a pizza, a drink or garlic knots before checking out.");
                return false;
            }

            System.out.println("\n============ IL CONTO · Checkout  ============");
            System.out.print(order.getSummary());
            System.out.println("==================================");
            System.out.println("1) Confirm");
            System.out.println("0) Cancel");
            // keep asking until the customer picks 1 or 0
            while (true) {
                int choice = InputHelper.readInt("Choose an option: ");

                if (choice == 1) {
                    // confirmed: save the receipt file (named by date and time)
                    String fileName = ReceiptWriter.saveReceipt(order);
                    // null means saving failed; ReceiptWriter already explained why
                    if (fileName != null) {
                        System.out.println("Grazie mille! Your order is confirmed.");
                        System.out.println("Order confirmed! Receipt saved as " + fileName);
                    }
                    return true;
                } else if (choice == 0) {
                    // cancelled no receipt is saved, the order is thrown away
                    System.out.println("No problem, your order was cancelled. Ciao!");
                    return true;
                } else {
                    System.out.println("Scusi! That's not an option. Please choose 1 or 0.");
                }
            }
        }
    }

