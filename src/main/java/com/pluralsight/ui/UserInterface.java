package com.pluralsight.ui;
//importing all the models
import com.pluralsight.models.*;
import java.util.Scanner;
public class UserInterface {
    // creating refrence variables
    private Scanner userScanner = new Scanner(System.in);
    private Order UserOrder;

    //creating the HomeScreen
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\n================================");
            System.out.println("   Welcome to Milano Pizza  ");
            System.out.println("================================");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    UserOrder = new Order();

                    break;
                case 0:
                    System.out.println("Thanks for visiting PIZZA-licious. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option, please choose 1 or 0.");
            }
        }
    }


        // helps take in the input better
        // private method intented to be used onlu in the userInterface class
        private int readInt(String prompt) {
            while (true) {
                System.out.print(prompt);
                Scanner scanner;
                String input = scanner.nextLine().trim();
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a number.");
                }
            }
        }

}
