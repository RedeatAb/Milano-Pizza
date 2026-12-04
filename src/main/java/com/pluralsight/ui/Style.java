package com.pluralsight.ui;

// Colors, banner and headers that give the app its Italian look.
// The \u001B[...m codes are ANSI colors: IntelliJ's console and Git Bash show them as colors.
public class Style {
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String WHITE = "\u001B[97m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GRAY = "\u001B[90m";

    private static final String[] BANNER = {
            " __  __ _ _                     ____  _              ",
            "|  \\/  (_) | __ _ _ __   ___   |  _ \\(_)__________ _ ",
            "| |\\/| | | |/ _` | '_ \\ / _ \\  | |_) | |_  /_  / _` |",
            "| |  | | | | (_| | | | | (_) | |  __/| |/ / / / (_| |",
            "|_|  |_|_|_|\\__,_|_| |_|\\___/  |_|   |_/___/___\\__,_|"
    };

    // the Italian flag: green, white, red
    public static String flag(int width) {
        int part = width / 3;
        return GREEN + "█".repeat(part) + WHITE + "█".repeat(part) + RED + "█".repeat(part) + RESET;
    }

    public static void printBanner() {
        System.out.println();
        System.out.println(flag(54));
        for (int i = 0; i < BANNER.length; i++) {
            // first lines green, middle white, last lines red
            String color = i < 2 ? GREEN : (i < 4 ? WHITE : RED);
            System.out.println(BOLD + color + BANNER[i] + RESET);
        }
        System.out.println(flag(54));
        System.out.println(YELLOW + "              Autentica pizza italiana" + RESET);
    }

    // a section title like:  ══════ IL TUO ORDINE · Your Order ══════
    public static void printHeader(String italian, String english) {
        String title = " " + italian + " · " + english + " ";
        System.out.println();
        System.out.println(GREEN + "══════" + RESET + BOLD + WHITE + title + RESET + RED + "══════" + RESET);
    }

    public static void printLine() {
        System.out.println(GRAY + "─".repeat(54) + RESET);
    }

    public static void success(String message) {
        System.out.println(GREEN + "✔ " + message + RESET);
    }

    public static void error(String message) {
        System.out.println(RED + "✘ " + message + RESET);
    }

    public static String option(int number, String text) {
        return YELLOW + " " + number + ") " + RESET + text;
    }
}