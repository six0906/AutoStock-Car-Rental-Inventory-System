/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lenovo
 */
public class Customer {
    private String customerId;
    private String fullName;
    private String contactNumber;
    private String licenseNumber;
    private String address;

    public Customer(String customerId, String fullName, String contactNumber,
                    String licenseNumber, String address) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.licenseNumber = licenseNumber;
        this.address = address;
    }

    public String getCustomerId() { return customerId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String toFileString() {
        return customerId + "|" + fullName + "|" + contactNumber + "|" + licenseNumber + "|" + address;
    }

    @Override
    public String toString() {
        return customerId + " - " + fullName + " (" + licenseNumber + ")";
    }
}
