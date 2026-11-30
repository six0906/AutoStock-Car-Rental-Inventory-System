/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import data.DataStore;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import model.Car;
import model.Customer;
import model.Rental;
import util.ReceiptPrinter;
/**
 *
 * @author Admin
 */
public class RentalForm extends BaseForm {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RentalForm.class.getName());
    private Rental lastSavedRental = null;
    /**
     * Creates new form RentalForm
     */
    public RentalForm() {
        initComponents();
        
        jTextFieldRentDate.setText(LocalDate.now().toString());
        jTextFieldDays.setText("1");
        jLabelRentalID.setText(DataStore.generateNextRentalId());
        jLabelTotalCost.setText("PHP 0.00");
        jTextAreaReceipt.setText("Select a customer, car, rent date, and days,\nthen click 'Calculate Total' to preview the receipt.");

        loadDropdowns();

        jButtonCalculateTotal.addActionListener(e -> calculateTotal());
        jButtonConfirmRental.addActionListener(e -> confirmAndSaveRental());
    }
    
     private Rental buildRentalFromInputs() {
        if (jComboBoxCustomer.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please register a customer first before creating a rental.");
            return null;
        }

        Object selectedCarObj = jComboBoxAvailCar.getSelectedItem();
        if (selectedCarObj == null || "No Available Cars".equals(selectedCarObj.toString())) {
            JOptionPane.showMessageDialog(this, "No available vehicles to rent.");
            return null;
        }

        String customerId = jComboBoxCustomer.getSelectedItem().toString().split(" - ")[0].trim();
        String plateNumber = selectedCarObj.toString().split(" - ")[0].trim();

        Customer customer = DataStore.findCustomerById(customerId);
        Car car = DataStore.findCarByPlate(plateNumber);

        if (customer == null || car == null) {
            JOptionPane.showMessageDialog(this, "Selected customer or vehicle could not be found.");
            return null;
        }

        try {
            LocalDate rentDate = LocalDate.parse(jTextFieldRentDate.getText().trim());
            int days = Integer.parseInt(jTextFieldDays.getText().trim());

            if (days <= 0) {
                JOptionPane.showMessageDialog(this, "Number of days must be at least 1.");
                return null;
            }

            return new Rental(jLabelRentalID.getText().trim(), customer, car, rentDate, days);

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid Rent Date format. Please use YYYY-MM-DD (e.g., 2026-11-28).");
            return null;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid whole number for Number of Days.");
            return null;
        }
    }
     
    private void calculateTotal() {
        Rental preview = buildRentalFromInputs();
        if (preview != null) {
            jLabelTotalCost.setText(String.format("PHP %.2f", preview.getGrandTotal()));
            jTextAreaReceipt.setText(ReceiptPrinter.formatRentalReceipt(preview));
        }
    }
    
    private void confirmAndSaveRental() {
        Rental newRental = buildRentalFromInputs();
        if (newRental == null) return;

        Car rentedCar = DataStore.findCarByPlate(newRental.getPlateNumber());
        if (rentedCar != null) {
            rentedCar.setStatus("Rented");
        }

        DataStore.rentalList.add(newRental);
        DataStore.saveRentals();
        DataStore.saveCars();

        lastSavedRental = newRental;
        jLabelTotalCost.setText(String.format("PHP %.2f", newRental.getGrandTotal()));
        jTextAreaReceipt.setText(ReceiptPrinter.formatRentalReceipt(newRental));

        JOptionPane.showMessageDialog(this,
                "Rental " + newRental.getRentalId() + " confirmed! Vehicle " + newRental.getPlateNumber() + " is now marked as Rented.");

        jLabelRentalID.setText(DataStore.generateNextRentalId());
        jTextFieldDays.setText("1");
        loadDropdowns();
    }
    
    private void loadDropdowns() {
        jComboBoxCustomer.removeAllItems();
        for (Customer c : DataStore.customerList) {
            jComboBoxCustomer.addItem(c.toString());
        }

        jComboBoxAvailCar.removeAllItems();
        for (Car car : DataStore.carList) {
            if ("Available".equalsIgnoreCase(car.getStatus())) {
                jComboBoxAvailCar.addItem(car.toString());
            }
        }

        if (jComboBoxAvailCar.getItemCount() == 0) {
            jComboBoxAvailCar.addItem("No Available Cars");
            jButtonConfirmRental.setEnabled(false);
        } else {
            jButtonConfirmRental.setEnabled(true);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabelRentalID = new javax.swing.JLabel();
        jComboBoxCustomer = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jComboBoxAvailCar = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jTextFieldRentDate = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jTextFieldDays = new javax.swing.JTextField();
        jButtonCalculateTotal = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabelTotalCost = new javax.swing.JLabel();
        jButtonConfirmRental = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaReceipt = new javax.swing.JTextArea();
        jButtonPrintReceipt = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(17, 24, 39)));

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setText("Transaction Details");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel3.setText("Rental ID:");

        jLabelRentalID.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabelRentalID.setText("R-101");

        jComboBoxCustomer.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jComboBoxCustomer.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Select Customer:");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setText("Select Available Car:");

        jComboBoxAvailCar.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jComboBoxAvailCar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setText("Rent Date:");

        jTextFieldRentDate.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jTextFieldRentDate.setForeground(new java.awt.Color(17, 24, 39));
        jTextFieldRentDate.setText("YYYY - MM - DD");
        jTextFieldRentDate.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(209, 213, 219)), javax.swing.BorderFactory.createEmptyBorder(2, 8, 2, 8)));

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setText("Number of Days:");

        jTextFieldDays.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jTextFieldDays.setForeground(new java.awt.Color(17, 24, 39));
        jTextFieldDays.setText("3");
        jTextFieldDays.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(209, 213, 219)), javax.swing.BorderFactory.createEmptyBorder(2, 8, 2, 8)));

        jButtonCalculateTotal.setBackground(new java.awt.Color(37, 99, 235));
        jButtonCalculateTotal.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jButtonCalculateTotal.setForeground(new java.awt.Color(255, 255, 255));
        jButtonCalculateTotal.setText("Calculate Total");
        jButtonCalculateTotal.setBorderPainted(false);
        jButtonCalculateTotal.setContentAreaFilled(false);
        jButtonCalculateTotal.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonCalculateTotal.setFocusPainted(false);
        jButtonCalculateTotal.setOpaque(true);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel7.setText("Total Cost:");

        jLabelTotalCost.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabelTotalCost.setText("PHP 7500.00");

        jButtonConfirmRental.setBackground(new java.awt.Color(75, 85, 99));
        jButtonConfirmRental.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jButtonConfirmRental.setForeground(new java.awt.Color(255, 255, 255));
        jButtonConfirmRental.setText("Confirm and Save Rental");
        jButtonConfirmRental.setBorderPainted(false);
        jButtonConfirmRental.setContentAreaFilled(false);
        jButtonConfirmRental.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonConfirmRental.setFocusPainted(false);
        jButtonConfirmRental.setOpaque(true);

        jSeparator1.setBackground(new java.awt.Color(75, 85, 99));
        jSeparator1.setForeground(new java.awt.Color(75, 85, 99));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButtonConfirmRental)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButtonCalculateTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelTotalCost))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(53, 53, 53))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldRentDate, javax.swing.GroupLayout.DEFAULT_SIZE, 392, Short.MAX_VALUE)
                            .addComponent(jTextFieldDays)))
                    .addComponent(jLabel6)
                    .addComponent(jLabel5)
                    .addComponent(jLabel2)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelRentalID))
                    .addComponent(jComboBoxCustomer, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxAvailCar, 0, 516, Short.MAX_VALUE)
                    .addComponent(jSeparator1))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(10, 10, 10)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabelRentalID))
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxAvailCar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldRentDate, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jTextFieldDays, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonCalculateTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTotalCost)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addComponent(jButtonConfirmRental, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        jPanel3.setBackground(new java.awt.Color(17, 24, 39));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(17, 24, 39)));

        jLabel11.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Rental Summary & Receipt");

        jTextAreaReceipt.setEditable(false);
        jTextAreaReceipt.setColumns(20);
        jTextAreaReceipt.setFont(new java.awt.Font("JetBrains Mono NL", 1, 13)); // NOI18N
        jTextAreaReceipt.setRows(5);
        jTextAreaReceipt.setText("         \n         \t             AutoStock Car Rental Services\n              \t                        Car Rental Receipt\n -----------------------------------------------------------------------------------------\n\n   Rental ID: R-101\n   Customer: Juan Cruz\n   Vehicle: Toyota Vios\n   Days: 3\n   Expected Return Date: YYYY-MM-DD \n   Daily Rate: 2500.00\n \n -----------------------------------------------------------------------------------------\n\nTotal: 7500.00");
        jScrollPane1.setViewportView(jTextAreaReceipt);

        jButtonPrintReceipt.setBackground(new java.awt.Color(37, 99, 235));
        jButtonPrintReceipt.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jButtonPrintReceipt.setForeground(new java.awt.Color(255, 255, 255));
        jButtonPrintReceipt.setText("Print/Export Receipt");
        jButtonPrintReceipt.setBorderPainted(false);
        jButtonPrintReceipt.setContentAreaFilled(false);
        jButtonPrintReceipt.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonPrintReceipt.setFocusPainted(false);
        jButtonPrintReceipt.setOpaque(true);
        jButtonPrintReceipt.addActionListener(this::jButtonPrintReceiptActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel11)
                        .addGap(0, 296, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButtonPrintReceipt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 482, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonPrintReceipt)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(131, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonPrintReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPrintReceiptActionPerformed
        if (lastSavedRental == null) {
            JOptionPane.showMessageDialog(this, "Please click 'Confirm and Save Rental' first before exporting the receipt.");
            return;
        }

        try {
            String fileName = ReceiptPrinter.exportToTxt(lastSavedRental);
            JOptionPane.showMessageDialog(this, "Receipt successfully exported to:\n" + fileName);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to export receipt:\n" + e.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButtonPrintReceiptActionPerformed
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new RentalForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonCalculateTotal;
    private javax.swing.JButton jButtonConfirmRental;
    private javax.swing.JButton jButtonPrintReceipt;
    private javax.swing.JComboBox<String> jComboBoxAvailCar;
    private javax.swing.JComboBox<String> jComboBoxCustomer;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelRentalID;
    private javax.swing.JLabel jLabelTotalCost;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextArea jTextAreaReceipt;
    private javax.swing.JTextField jTextFieldDays;
    private javax.swing.JTextField jTextFieldRentDate;
    // End of variables declaration//GEN-END:variables
}
