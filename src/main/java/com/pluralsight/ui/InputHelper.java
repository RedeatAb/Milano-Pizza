package com.pluralsight.ui;

import java.util.Scanner;
import static com.pluralsight.ui.Colors.*;

// Our helper for talking to the customer.
// Every screen  asks questions through this class
public class InputHelper {
    // Just ONE Scanner for the whole app.
    // Having several Scanners reading the keyboard at once can cause input to get lost
    private static Scanner scanner = new Scanner(System.in);

    // Asks for a whole number and keeps asking until the customer types one.
    // We read the whole line first, then turn it into a number

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            // trim() removes extra spaces
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
    // Accepts y, yes, n or no, in any capitals, and returns true for yes, false for no.
    public static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.println("Scusi! Please type y or n.");
        }
    }
    // Shows a numbered menu and returns the customer's pick.


    // Shows a numbered menu inside a box and returns the customer's pick.
    // The menu starts at 1, so the screen subtracts 1 to find the item in its array.
    public static int chooseOption(String title, String[] options, boolean allowDone) {
        // top of the box: green line + bold title
        boxTop(title);

        // each option gets a gold number (i starts at 0, the menu starts at 1)
        for (int i = 0; i < options.length; i++) {
            boxOption(i + 1, options[i]);
        }

        // If allowDone is true, a "0) Done" option is added so the customer can finish a list.
        if (allowDone) {
            boxOption(0, GRAY + "Done" + RESET);
        }

        // bottom of the box: red line
        boxBottom();

        // keep asking until we get a number that's actually on the menu
        while (true) {
            int choice = readInt("Choose: ");
            if (choice >= 1 && choice <= options.length) {
                return choice;   // a real menu option
            }
            if (allowDone && choice == 0) {
                return 0;        // the customer is done with this list
            }
            System.out.println(RED + "Scusi! That's not on the menu, try again." + RESET);
        }
    }
}