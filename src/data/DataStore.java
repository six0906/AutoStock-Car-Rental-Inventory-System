/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import java.io.*;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import model.Car;
import model.Customer;
import model.Rental;
/**
 *
 * @author Lenovo
 */
public class DataStore {
    public static final String DATA_DIR = resolveDataDir();
    public static final String RECEIPTS_DIR = DATA_DIR + File.separator + "Receipts";

    private static final String ADMINS_FILE = DATA_DIR + File.separator + "admins.txt";
    private static final String CARS_FILE = DATA_DIR + File.separator + "cars.txt";
    private static final String CUSTOMERS_FILE = DATA_DIR + File.separator + "customers.txt";
    private static final String RENTALS_FILE = DATA_DIR + File.separator + "rentals.txt";

    public static Map<String, String> adminAccounts = new LinkedHashMap<>();
    public static List<Car> carList = new ArrayList<>();
    public static List<Customer> customerList = new ArrayList<>();
    public static List<Rental> rentalList = new ArrayList<>();
    private static boolean loaded = false;

    private static String resolveDataDir() {
        try {
            File codeLocation = new File(DataStore.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            File dir = codeLocation.isFile() ? codeLocation.getParentFile() : codeLocation;
            while (dir != null) {
                if (new File(dir, "AutoStock_Data").exists() || new File(dir, "build.xml").exists() || new File(dir, "pom.xml").exists()) {
                    return new File(dir, "AutoStock_Data").getAbsolutePath();
                }
                dir = dir.getParentFile();
            }
        } catch (URISyntaxException ignored) {
        }
        return new File(System.getProperty("user.dir"), "AutoStock_Data").getAbsolutePath();
    }
    
    public static boolean containsPipe(String... values) {
        for (String v : values) {
            if (v != null && v.contains("|")) {
                return true;
            }
        }
        return false;
    }
    
    public static void ensureDataFolders() {
        File dataFolder = new File(DATA_DIR);
        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
        }
        File receiptsFolder = new File(RECEIPTS_DIR);
        if (!receiptsFolder.exists()) {
            receiptsFolder.mkdirs();
        }
    }

    public static boolean authenticate(String username, String password) {
        ensureLoaded();
        if (username == null || password == null) return false;
        String storedPassword = adminAccounts.get(username.trim());
        return storedPassword != null && storedPassword.equals(password.trim());
    }

    public static void ensureLoaded() {
        if (!loaded) {
            loadAllData();
            loaded = true;
        }
    }

   public static void loadAllData() {
        ensureDataFolders();
        loadAdmins();
        loadCars();
        loadCustomers();
        loadRentals();
    }
    public static void loadAdmins() {
        ensureDataFolders();
        adminAccounts.clear();
        File file = new File(ADMINS_FILE);
        if (!file.exists()) {
            // Seed 4 default admin accounts on first run
            adminAccounts.put("admin", "admin123");
            adminAccounts.put("admin2", "admin234");
            adminAccounts.put("admin3", "admin345");
            adminAccounts.put("admin4", "admin456");
            saveAdmins();
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNum = 0;
            int skipped = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|", -1);
                if (p.length == 2) {
                    adminAccounts.put(p[0].trim(), p[1].trim());
                } else {
                    skipped++;
                }
            }
            if (skipped > 0) {
                JOptionPane.showMessageDialog(null, skipped + " malformed line(s) were skipped in " + ADMINS_FILE, "Data Format Warning", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading admin accounts from " + ADMINS_FILE + ":\n" + e.getMessage(), "File Read Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void saveAdmins() {
        ensureDataFolders();
        try (PrintWriter pw = new PrintWriter(new FileWriter(ADMINS_FILE))) {
            for (Map.Entry<String, String> entry : adminAccounts.entrySet()) {
                pw.println(entry.getKey() + "|" + entry.getValue());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving admin accounts to " + ADMINS_FILE + ":\n" + e.getMessage(), "File Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void loadCars() {
        ensureDataFolders();
        carList.clear();
        File file = new File(CARS_FILE);
        if (!file.exists()) {
            carList.add(new Car("ABC-1234", "Automatic", 5, "Toyota", "Vios", 2023, 2500.00, "Available"));
            carList.add(new Car("XYZ-5678", "Manual", 7, "Mitsubishi", "Xpander", 2024, 3500.00, "Available"));
            carList.add(new Car("DEF-9012", "Automatic", 5, "Honda", "Civic", 2022, 3200.00, "Available"));
            saveCars();
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int skipped = 0;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|", -1);
                if (p.length == 8) {
                    carList.add(new Car(
                        p[0].trim(),
                        p[1].trim(),
                        Integer.parseInt(p[2].trim()),
                        p[3].trim(),
                        p[4].trim(),
                        Integer.parseInt(p[5].trim()),
                        Double.parseDouble(p[6].trim()),
                        p[7].trim()
                    ));
                } else {
                    skipped++;
                }
            }
            if (skipped > 0) {
                JOptionPane.showMessageDialog(null, skipped + " malformed line(s) were skipped in " + CARS_FILE, "Data Format Warning", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading vehicles from " + CARS_FILE + ":\n" + e.getMessage(), "File Read Error", JOptionPane.ERROR_MESSAGE);
        }
    }

   public static void saveCars() {
        ensureDataFolders();
        try (PrintWriter pw = new PrintWriter(new FileWriter(CARS_FILE))) {
            for (Car c : carList) {
                pw.println(c.toFileString());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving vehicles to " + CARS_FILE + ":\n" + e.getMessage(), "File Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static Car findCarByPlate(String plate) {
        for (Car c : carList) {
            if (c.getPlateNumber().equalsIgnoreCase(plate.trim())) {
                return c;
            }
        }
        return null;
    }

    
    public static void loadCustomers() {
        ensureDataFolders();
        customerList.clear();
        File file = new File(CUSTOMERS_FILE);
        if (!file.exists()) {
            customerList.add(new Customer("C-101", "Juan Luna", "09171234567", "N01-23-456789", "Legazpi City"));
            customerList.add(new Customer("C-102", "Maria Makiling", "09189876543", "N02-34-567890", "Daraga, Albay"));
            saveCustomers();
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int skipped = 0;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|", -1);
                if (p.length == 5) {
                    customerList.add(new Customer(
                        p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), p[4].trim()
                    ));
                } else {
                    skipped++;
                }
            }
            if (skipped > 0) {
                JOptionPane.showMessageDialog(null, skipped + " malformed line(s) were skipped in " + CUSTOMERS_FILE, "Data Format Warning", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading customers from " + CUSTOMERS_FILE + ":\n" + e.getMessage(), "File Read Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void saveCustomers() {
        ensureDataFolders();
        try (PrintWriter pw = new PrintWriter(new FileWriter(CUSTOMERS_FILE))) {
            for (Customer c : customerList) {
                pw.println(c.toFileString());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving customers to " + CUSTOMERS_FILE + ":\n" + e.getMessage(), "File Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static Customer findCustomerById(String id) {
        for (Customer c : customerList) {
            if (c.getCustomerId().equalsIgnoreCase(id.trim())) {
                return c;
            }
        }
        return null;
    }

     public static void loadRentals() {
        ensureDataFolders();
        rentalList.clear();
        File file = new File(RENTALS_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int skipped = 0;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|", -1);
                if (p.length == 15) {
                    LocalDate actual = "NONE".equals(p[8].trim()) ? null : LocalDate.parse(p[8].trim());
                    rentalList.add(new Rental(
                        p[0].trim(),
                        p[1].trim(),
                        p[2].trim(),
                        p[3].trim(),
                        p[4].trim(),
                        LocalDate.parse(p[5].trim()),
                        Integer.parseInt(p[6].trim()),
                        LocalDate.parse(p[7].trim()),
                        actual,
                        Double.parseDouble(p[9].trim()),
                        Double.parseDouble(p[10].trim()),
                        Long.parseLong(p[11].trim()),
                        Double.parseDouble(p[12].trim()),
                        Double.parseDouble(p[13].trim()),
                        p[14].trim()
                    ));
                } else {
                    skipped++;
                }
            }
            if (skipped > 0) {
                JOptionPane.showMessageDialog(null, skipped + " malformed line(s) were skipped in " + RENTALS_FILE, "Data Format Warning", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading rentals from " + RENTALS_FILE + ":\n" + e.getMessage(), "File Read Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void saveRentals() {
        ensureDataFolders();
        try (PrintWriter pw = new PrintWriter(new FileWriter(RENTALS_FILE))) {
            for (Rental r : rentalList) {
                pw.println(r.toFileString());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving rentals to " + RENTALS_FILE + ":\n" + e.getMessage(), "File Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static Rental findRentalById(String id) {
        for (Rental r : rentalList) {
            if (r.getRentalId().equalsIgnoreCase(id.trim())) {
                return r;
            }
        }
        return null;
    }

    public static String generateNextRentalId() {
        int max = 100;
        for (Rental r : rentalList) {
            try {
                int num = Integer.parseInt(r.getRentalId().replaceAll("[^0-9]", ""));
                if (num > max) max = num;
            } catch (NumberFormatException ignored) {}
        }
        return "R-" + (max + 1);
    }

    public static String generateNextCustomerId() {
        int max = 100;
        for (Customer c : customerList) {
            try {
                int num = Integer.parseInt(c.getCustomerId().replaceAll("[^0-9]", ""));
                if (num > max) max = num;
            } catch (NumberFormatException ignored) {}
        }
        return "C-" + (max + 1);
    }
}
