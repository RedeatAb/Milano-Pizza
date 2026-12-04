package com.pluralsight.util;
import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    private static final String RECEIPTS_FOLDER = "src/main/resources/receipts";
    private static final DateTimeFormatter FILE_NAME_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

    // Returns the file name it saved, or null if saving failed
    public static String saveReceipt(Order order) {
        LocalDateTime placedAt = LocalDateTime.now();
        String fileName = placedAt.format(FILE_NAME_FORMAT) + ".txt";   // e.g. 20261203-221530.txt

        // create the receipts folder if it doesn't exist yet
        File folder = new File(RECEIPTS_FOLDER);
        folder.mkdirs();

        File file = new File(folder, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("==================================\n");
            writer.write("          PIZZA-licious\n");
            writer.write("==================================\n");
            writer.write("Order placed: " + placedAt.format(DISPLAY_FORMAT) + "\n\n");
            writer.write(order.getSummary());
            writer.write("==================================\n");
            writer.write("     Thank you for your order!\n");
            return fileName;
        } catch (IOException e) {
            System.out.println("Sorry, the receipt could not be saved: " + e.getMessage());
            return null;
        }
    }
}
}
