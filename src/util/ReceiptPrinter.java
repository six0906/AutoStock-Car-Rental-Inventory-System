/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import data.DataStore;
import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import model.Rental;
/**
 *
 * @author Lenovo
 */
public class ReceiptPrinter {
        
     public static String formatRentalReceipt(Rental r) {
        StringBuilder sb = new StringBuilder();
        sb.append("==================================================\n");
        sb.append("            AUTOSTOCK CAR RENTAL SYSTEM           \n");
        sb.append("           OFFICIAL TRANSACTION RECEIPT           \n");
        sb.append("==================================================\n");
        sb.append(String.format("Rental ID          : %s%n", r.getRentalId()));
        sb.append(String.format("Status             : %s%n", r.getStatus()));
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("Customer           : %s (%s)%n", r.getCustomerName(), r.getCustomerId()));
        sb.append(String.format("Vehicle            : %s [%s]%n", r.getCarModel(), r.getPlateNumber()));
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("Rent Date          : %s%n", r.getRentDate()));
        sb.append(String.format("Duration           : %d day(s)%n", r.getDays()));
        sb.append(String.format("Expected Return    : %s%n", r.getExpectedReturnDate()));

        if (r.getActualReturnDate() != null) {
            sb.append(String.format("Actual Return      : %s%n", r.getActualReturnDate()));
        }

        sb.append("--------------------------------------------------\n");
        sb.append(String.format("Daily Rate         : PHP %.2f%n", r.getDailyRate()));
        sb.append(String.format("Base Rental Total  : PHP %.2f%n", r.getBaseTotal()));

        if (r.getActualReturnDate() != null || r.getPenaltyFee() > 0) {
            sb.append(String.format("Overdue Days       : %d day(s)%n", r.getOverdueDays()));
            sb.append(String.format("Late Penalty Fee   : PHP %.2f%n", r.getPenaltyFee()));
        }

        sb.append("==================================================\n");
        sb.append(String.format("GRAND TOTAL        : PHP %.2f%n", r.getGrandTotal()));
        sb.append("==================================================\n");
        sb.append("         Thank you for choosing AutoStock!        \n");
        return sb.toString();
    }

    public static String exportToTxt(Rental r) throws IOException {
        DataStore.ensureDataFolders();
        File receiptsDir = new File(DataStore.RECEIPTS_DIR);
        String fileName = "Receipt_" + r.getRentalId() + ".txt";
        File file = new File(receiptsDir, fileName);

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.print(formatRentalReceipt(r));
        }

        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(file);
            }
        } catch (Exception ignored) {
        }

        return "Folder: " + receiptsDir.getAbsolutePath() + "\nFile: " + file.getName();
    }
}
