/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lenovo
 */
public class Car {
    private String plateNumber;
    private String transmission;
    private int seating;
    private String brand;
    private String model;
    private int yearModel;
    private double dailyRate;
    private String status;

    public Car(String plateNumber, String transmission, int seating, String brand,
               String model, int yearModel, double dailyRate, String status) {
        this.plateNumber = plateNumber;
        this.transmission = transmission;
        this.seating = seating;
        this.brand = brand;
        this.model = model;
        this.yearModel = yearModel;
        this.dailyRate = dailyRate;
        this.status = status;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getTransmission() { return transmission; }
    public void setTransmission(String transmission) { this.transmission = transmission; }
    public int getSeating() { return seating; }
    public void setSeating(int seating) { this.seating = seating; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYearModel() { return yearModel; }
    public void setYearModel(int yearModel) { this.yearModel = yearModel; }
    public double getDailyRate() { return dailyRate; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFullModelName() {
        return brand + " " + model + " (" + yearModel + ")";
    }

    public String toFileString() {
        return plateNumber + "|" + transmission + "|" + seating + "|" + brand + "|"
             + model + "|" + yearModel + "|" + dailyRate + "|" + status;
    }

    @Override
    public String toString() {
        return plateNumber + " - " + brand + " " + model + " (" + transmission + ", " + seating + "-Seater) - PHP " + String.format("%.2f", dailyRate) + "/day";
    }
}
