
# Electricity Billing System

## Internship Details
- **Internship ID:** [Enter your Internship ID]
- **Intern Name:** [Enter Your Full Name]
- **Internship Duration:** [Enter Number of Weeks]
- **Project Name:** Electricity Billing System

## Project Overview
The Electricity Billing System is a Java-based application designed to calculate electricity bills based on customer meter readings.

It calculates electricity consumption, generates the bill amount, and saves customer billing records in a CSV file.

## Objectives
- To calculate electricity consumption.
- To generate electricity bills automatically.
- To maintain customer billing records.
- To reduce manual billing calculations.

## Technologies Used
- Java
- Visual Studio Code
- GitHub
- CSV File Handling

## Features
1. Customer ID and name entry.
2. Previous and current meter readings.
3. Automatic unit calculation.
4. Automatic electricity bill calculation.
5. Display generated electricity bill.
6. Save billing records in CSV format.

## Billing Calculation

| Units | Rate |
|---|---|
| First 100 units | Rs. 1.50/unit |
| Next 100 units | Rs. 2.50/unit |
| Above 200 units | Rs. 4.00/unit |
| Fixed charge | Rs. 50 |

*Note: These are illustrative project rates, not official electricity tariffs.*

## Project Structure
```text
Electricity-Billing-System/
│
├── src/
│   └── ElectricityBilling.java
│
├── README.md
├── bills.csv
├── screenshots/
└── documentation/
```

## How to Run
1. Install Java JDK.
2. Clone or download this repository.
3. Open the project folder in VS Code.
4. Compile the Java program:
   `javac -d out src/ElectricityBilling.java`
5. Run the program:
   `java -cp out ElectricityBilling`

## Expected Output
The application displays customer details, electricity units consumed, and the calculated electricity bill.

## Conclusion
This project demonstrates the use of Java programming, conditional statements, user input, calculations, and file handling to develop a simple Electricity Billing System.
