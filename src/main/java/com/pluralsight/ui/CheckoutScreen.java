
package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.util.ReceiptWriter;

import static com.pluralsight.ui.Colors.*;

// The Checkout screen ("Il Conto" means "the bill").
// Shows the customer everything they ordered and the total,
// then lets them confirm (we save a receipt) or cancel.
public class CheckoutScreen {

    // Returns true when the order is finished (confirmed or cancelled),
    // so UserInterface knows to go back to the home screen.
    // Returns false when the order is empty, so the customer stays and adds something.
    public boolean checkout(Order order) {
        // spec rule: you can't check out with nothing.
        // No pizza is fine, but then there has to be a drink or garlic knots.
        if (!order.isValid()) {
            System.out.println(RED + "\nScusi! Your order is empty. Add a pizza, a drink or garlic knots before checking out." + RESET);
            return false;
        }

        // ----- the bill, inside a box -----
        boxTop("IL CONTO · Checkout");

        // print the order summary one line at a time, each with the box's side border.
        // The TOTAL line gets bold green so it stands out.
        for (String line : order.getSummary().split("\n")) {
            if (line.trim().startsWith("TOTAL")) {
                System.out.println(GRAY + "│ " + RESET + BOLD + GREEN + line.trim() + RESET);
            } else {
                System.out.println(GRAY + "│ " + RESET + line);
            }
        }

        // ----- confirm or cancel, in the same box -----
        System.out.println(GRAY + "├" + "─".repeat(46) + RESET);
        boxOption(1, "Confirm   " + GRAY + "· Conferma" + RESET);
        boxOption(0, "Cancel    " + GRAY + "· Annulla" + RESET);
        boxBottom();

        // keep asking until the customer picks 1 or 0
        while (true) {
            int choice = InputHelper.readInt("Choose an option: ");

            if (choice == 1) {
                // confirmed: save the receipt file (named by date and time)
                String fileName = ReceiptWriter.saveReceipt(order);
                if (fileName != null) {   // null means saving failed; ReceiptWriter already explained why
                    System.out.println(GREEN + "Grazie mille! Your order is confirmed. 🍕" + RESET);
                    System.out.println(GRAY + "Receipt saved as " + fileName + ". Buon appetito!" + RESET);
                }
                return true;
            } else if (choice == 0) {
                // cancelled: no receipt is saved, the order is thrown away
                System.out.println(RED + "No problem, your order was cancelled. Ciao!" + RESET);
                return true;
            } else {
                System.out.println(RED + "Scusi! That's not an option. Please choose 1 or 0." + RESET);
            }
        }
    }
}

