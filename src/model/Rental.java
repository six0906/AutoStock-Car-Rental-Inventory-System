/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author Lenovo
 */
public class Rental {
    private String rentalId;
    private String customerId;
    private String customerName;
    private String plateNumber;
    private String carModel;
    private LocalDate rentDate;
    private int days;
    private LocalDate expectedReturnDate;
    private LocalDate actualReturnDate;
    private double dailyRate;
    private double baseTotal;
    private long overdueDays;
    private double penaltyFee;
    private double grandTotal;
    private String status; // "Active" or "Completed"

    // Constructor for creating a new rental in RentalForm
    public Rental(String rentalId, Customer customer, Car car, LocalDate rentDate, int days) {
        this.rentalId = rentalId;
        this.customerId = customer.getCustomerId();
        this.customerName = customer.getFullName();
        this.plateNumber = car.getPlateNumber();
        this.carModel = car.getBrand() + " " + car.getModel();
        this.rentDate = rentDate;
        this.days = days;
        this.expectedReturnDate = rentDate.plusDays(days);
        this.actualReturnDate = null;
        this.dailyRate = car.getDailyRate();
        this.baseTotal = this.dailyRate * days;
        this.overdueDays = 0;
        this.penaltyFee = 0.0;
        this.grandTotal = this.baseTotal;
        this.status = "Active";
    }

    // Constructor for loading existing records from rentals.txt
    public Rental(String rentalId, String customerId, String customerName, String plateNumber,
                  String carModel, LocalDate rentDate, int days, LocalDate expectedReturnDate,
                  LocalDate actualReturnDate, double dailyRate, double baseTotal,
                  long overdueDays, double penaltyFee, double grandTotal, String status) {
        this.rentalId = rentalId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.plateNumber = plateNumber;
        this.carModel = carModel;
        this.rentDate = rentDate;
        this.days = days;
        this.expectedReturnDate = expectedReturnDate;
        this.actualReturnDate = actualReturnDate;
        this.dailyRate = dailyRate;
        this.baseTotal = baseTotal;
        this.overdueDays = overdueDays;
        this.penaltyFee = penaltyFee;
        this.grandTotal = grandTotal;
        this.status = status;
    }

    // Calculates late fees when returning a vehicle
    public void calculateReturnCharges(LocalDate returnDate) {
        this.actualReturnDate = returnDate;
        if (returnDate.isAfter(expectedReturnDate)) {
            this.overdueDays = ChronoUnit.DAYS.between(expectedReturnDate, returnDate);
            this.penaltyFee = this.overdueDays * this.dailyRate;
        } else {
            this.overdueDays = 0;
            this.penaltyFee = 0.0;
        }
        this.grandTotal = this.baseTotal + this.penaltyFee;
    }

    public String getRentalId() { return rentalId; }
    public String getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getPlateNumber() { return plateNumber; }
    public String getCarModel() { return carModel; }
    public LocalDate getRentDate() { return rentDate; }
    public int getDays() { return days; }
    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public double getDailyRate() { return dailyRate; }
    public double getBaseTotal() { return baseTotal; }
    public long getOverdueDays() { return overdueDays; }
    public double getPenaltyFee() { return penaltyFee; }
    public double getGrandTotal() { return grandTotal; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String toFileString() {
        String actualStr = (actualReturnDate == null) ? "NONE" : actualReturnDate.toString();
        return rentalId + "|" + customerId + "|" + customerName + "|" + plateNumber + "|"
             + carModel + "|" + rentDate + "|" + days + "|" + expectedReturnDate + "|"
             + actualStr + "|" + dailyRate + "|" + baseTotal + "|" + overdueDays + "|"
             + penaltyFee + "|" + grandTotal + "|" + status;
    }
}
