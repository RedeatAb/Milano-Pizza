package com.pluralsight.util;
import com.pluralsight.models.Order;
//importing neccesary files
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//Saves each confirmed order to its own receipt text file
public class ReceiptWriter {
    // folder where all receipts are saved
    private static final String RECEIPTS_FOLDER = "src/main/resources/receipts";
    //  correct file name format using date formatter
    private static final DateTimeFormatter FILE_NAME_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

    // Returns the file name it saved, or null if saving failed
    public static String saveReceipt(Order order) {
        LocalDateTime placedAt = LocalDateTime.now();
        // turn that time into the file name
        String fileName = placedAt.format(FILE_NAME_FORMAT) + ".txt";   // e.g. 20261203-221530.txt

        // create the receipts folder if it doesn't exist yet
        File folder = new File(RECEIPTS_FOLDER);
        folder.mkdirs();

        // the receipt file inside the receipts folder
        File file = new File(folder, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            //  shop name
            writer.write("==========================================\n");
            writer.write("   ~ ~ ~   M I L A N O   P I Z Z A   ~ ~ ~\n");
            writer.write("         Autentica pizza italiana\n");
            writer.write("==========================================\n");

            // recepiet with the  displaying the date and time
            writer.write(" RICEVUTA (Receipt)\n");
            writer.write(" Data: " + placedAt.format(DISPLAY_FORMAT) + "\n");
            writer.write("------------------------------------------\n");

            // every item and the total, same text as the checkout screen
            writer.write(order.getSummary());

            // ending messages
            writer.write("------------------------------------------\n");
            writer.write("      Grazie mille! Buon appetito!\n");
            writer.write("             Arrivederci!\n");
            writer.write("==========================================\n");
            return fileName;
        } catch (IOException e) {
            // nice message instead of crashing
            System.out.println("Sorry, the receipt could not be saved: " + e.getMessage());
            return null;
        }
    }
}

