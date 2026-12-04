package com.pluralsight.ui;

// All the console colors in one place, plus the box borders for menus.
// The codes are ANSI colors: they tell the console "print in this color from now on".
// Always end with RESET, or everything after it stays colored.
public class Colors {
    // Italian flag colors
    public static final String GREEN = "\u001B[32m";
    public static final String WHITE = "\u001B[97m";
    public static final String RED = "\u001B[31m";

    // extras for menus and messages
    public static final String YELLOW = "\u001B[33m";   // menu numbers
    public static final String GRAY = "\u001B[90m";     // borders and hints
    public static final String BOLD = "\u001B[1m";

    public static final String RESET = "\u001B[0m";     // back to normal text

    // ===== BOXES =====
    // A menu box: green line on top, red line on the bottom (like the flag).
    // The right side is left open on purpose, so long lines never push the border out of line.
    private static final int BOX_WIDTH = 46;

    // top of the box with the title
    public static void boxTop(String title) {
        System.out.println();
        System.out.println(GREEN + "╭" + "─".repeat(BOX_WIDTH) + RESET);
        System.out.println(GREEN + "│ " + RESET + BOLD + title + RESET);
        System.out.println(GRAY + "├" + "─".repeat(BOX_WIDTH) + RESET);
    }

    // one numbered line inside the box, with a gold number
    public static void boxOption(int number, String text) {
        System.out.println(GRAY + "│  " + RESET + YELLOW + number + ") " + RESET + text);
    }

    // bottom of the box
    public static void boxBottom() {
        System.out.println(RED + "╰" + "─".repeat(BOX_WIDTH) + RESET);
    }
}