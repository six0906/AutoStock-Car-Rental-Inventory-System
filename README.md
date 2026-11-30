# AutoStock – Car Rental Management System

AutoStock is a desktop car rental management system built with **Java Swing**. It lets rental staff log in, manage the vehicle fleet and customer records, create rentals, process returns, and generate printable receipts. All data is stored in plain text files, so no database setup is needed.

## Features

- **Admin login:** only registered admin accounts can access the system.
- **Manage Vehicles:** add, update, delete, search, and filter vehicles (by transmission and seating capacity). Each vehicle has a status of `Available`, `Rented`, or `Maintenance`.
- **Manage Customers:** add, update, delete, and search customer records (name, contact number, license number, address).
- **Rent a Car:** pick a customer and an available car, set the rent date and number of days, preview the total and receipt, then confirm. The car is automatically marked `Rented`.
- **Return and Receipt:** process a return, automatically compute overdue days and the late penalty, mark the car `Available` again, and generate a receipt.
- **Receipts:** every completed transaction is saved as a text file in `AutoStock_Data/Receipts/`.

## Business Rules

| Rule | Details |
|------|---------|
| Base rental total | Daily rate × number of days |
| Late penalty | Overdue days × the car's daily rate |
| Grand total | Base rental total + late penalty |
| Minimum rental | At least 1 day |
| Date format | `YYYY-MM-DD` (e.g., `2026-11-28`) |
| Return date | Cannot be earlier than the rent date |
| Vehicle year model | Between 2012 and the current year |
| Daily rate | Must be greater than 0 |
| Plate numbers | Must be unique and cannot be blank |
| Deleting vehicles | A vehicle that is currently `Rented` cannot be deleted |
| Data fields | The `\|` (pipe) character is not allowed in input, since it is used as the file delimiter |

## Tech Stack

- **Language:** Java (Swing GUI)
- **IDE / build tool:** Apache NetBeans (Ant project)
- **Layout library:** AbsoluteLayout (included in `dist/lib/`)
- **Storage:** Pipe-delimited `.txt` files

## Project Structure

```
AutoStock/
├── src/
│   ├── data/
│   │   └── DataStore.java         # Loads/saves all data files, authentication, ID generation
│   ├── model/
│   │   ├── Car.java               # Vehicle model
│   │   ├── Customer.java          # Customer model
│   │   └── Rental.java            # Rental model and penalty computation
│   ├── ui/
│   │   ├── Login.java             # Login screen (entry point)
│   │   ├── MainMenu.java          # Main menu
│   │   ├── ManageVehicles.java    # Vehicle management
│   │   ├── CustomerForm.java      # Customer management
│   │   ├── RentalForm.java        # Rent a car
│   │   ├── ReturnForm.java        # Return and receipt
│   │   └── BaseForm.java          # Shared base form/header
│   └── util/
│       └── ReceiptPrinter.java    # Formats and saves receipts
├── AutoStock_Data/
│   ├── admins.txt                 # username|password
│   ├── cars.txt                   # plate|transmission|seating|brand|model|year|dailyRate|status
│   ├── customers.txt              # id|name|contact|license|address
│   ├── rentals.txt                # rental records
│   └── Receipts/                  # Generated receipts (Receipt_R-XXX.txt)
├── dist/
│   ├── AutoStock.jar              # Runnable build
│   └── lib/AbsoluteLayout.jar
├── nbproject/                     # NetBeans project settings
└── build.xml
```

## Getting Started

### Requirements

- A **JDK** installed (the NetBeans project is configured with a recent source level; if your JDK is older, change it under *Project Properties → Sources → Source/Binary Format*)
- **Apache NetBeans** (recommended for editing and building)

### Run from NetBeans

1. Clone or download this repository.
2. In NetBeans, go to **File → Open Project** and select the project folder.
3. Right-click the project and choose **Run** (the main class is `ui.Login`).

### Run the built JAR

From the project folder:

```
java -jar dist/AutoStock.jar
```

> Run the JAR from the project folder so the app can find the `AutoStock_Data` folder. The app looks for it relative to the working directory and parent folders.

## Default Admin Accounts

| Username | Password |
|----------|----------|
| admin | admin123 |
| admin2 | admin234 |
| admin3 | admin345 |
| admin4 | admin456 |

> These are sample credentials for development and demo use. Change or remove them in `AutoStock_Data/admins.txt` before using the system for anything real.

## Data Files

All data lives in the `AutoStock_Data` folder as pipe-delimited text files. You can open them in any text editor, but avoid editing them while the app is running. Malformed lines are skipped and the app shows a warning on load.

**Example vehicle line (`cars.txt`):**
```
ABC-1234|Automatic|5|Toyota|Vios|2023|2500.0|Available
```

**Example customer line (`customers.txt`):**
```
C-101|Juan Cruz|09171234567|N01-23-456789|Legazpi City
```

## Sample Receipt

```
==================================================
            AUTOSTOCK CAR RENTAL SYSTEM
           OFFICIAL TRANSACTION RECEIPT
==================================================
Rental ID          : R-108
Status             : Completed
--------------------------------------------------
Customer           : Rene Domingo (C-103)
Vehicle            : Toyota Veloz [NCX-4821]
--------------------------------------------------
Rent Date          : 2026-11-28
Duration           : 4 day(s)
Expected Return    : 2026-12-02
Actual Return      : 2026-12-05
--------------------------------------------------
Daily Rate         : PHP 3500.00
Base Rental Total  : PHP 14000.00
Overdue Days       : 3 day(s)
Late Penalty Fee   : PHP 10500.00
==================================================
GRAND TOTAL        : PHP 24500.00
==================================================
         Thank you for choosing AutoStock!
```

## Contributors

| Name | GitHub |
|------|--------|
| Adrian | [six0906](https://github.com/six0906) |
| Lance | [anthro-kafka](https://github.com/anthro-kafka) |
| Harrison | [Ellioo-037](https://github.com/Ellioo-037) |
| Francis | [gxstardust](https://github.com/gxstardust) |
| Angeline | [cisiw](https://github.com/cisiw) |
