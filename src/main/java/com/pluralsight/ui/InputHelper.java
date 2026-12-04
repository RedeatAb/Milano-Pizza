package com.pluralsight.ui;

import java.util.Scanner;

// Shared input methods for every screen.
// static = call them without creating an object: InputHelper.readInt("...")
public class InputHelper {
    private static Scanner scanner = new Scanner(System.in);   // the ONE scanner for the whole app

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.println("Please type y or n.");
        }
    }
    // Prints a numbered menu and keeps asking until the choice is valid (0 = done, if allowed)
    public static int chooseOption(String title, String[] options, boolean allowDone) {
        System.out.println("\n" + title);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
        if (allowDone) {
            System.out.println("0) Done");
        }

        while (true) {
            int choice = readInt("Choose: ");
            if (choice >= 1 && choice <= options.length) {
                return choice;
            }
            if (allowDone && choice == 0) {
                return 0;
            }
            System.out.println("Invalid choice, try again.");
        }

    }
}