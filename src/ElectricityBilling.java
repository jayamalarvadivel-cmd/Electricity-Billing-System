
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class ElectricityBilling {

    static double calculateBill(double units) {
        double amount;

        if (units <= 100) {
            amount = units * 1.50;
        } else if (units <= 200) {
            amount = (100 * 1.50)
                    + (units - 100) * 2.50;
        } else {
            amount = (100 * 1.50)
                    + (100 * 2.50)
                    + (units - 200) * 4.00;
        }

        return amount + 50;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   ELECTRICITY BILLING SYSTEM");
        System.out.println("================================");

        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Previous Reading: ");
        double previous = sc.nextDouble();

        System.out.print("Enter Current Reading: ");
        double current = sc.nextDouble();

        if (previous < 0 || current < previous) {
            System.out.println("Invalid meter readings!");
            sc.close();
            return;
        }

        double units = current - previous;
        double bill = calculateBill(units);

        System.out.println("\n========= ELECTRICITY BILL =========");
        System.out.println("Customer ID: " + id);
        System.out.println("Customer Name: " + name);
        System.out.println("Previous Reading: " + previous);
        System.out.println("Current Reading: " + current);
        System.out.println("Units Consumed: " + units);
        System.out.printf("Total Bill: Rs. %.2f%n", bill);
        System.out.println("====================================");

        try {
            FileWriter writer = new FileWriter("bills.csv", true);

            writer.write(id + "," + name + ","
                    + previous + "," + current + ","
                    + units + "," + bill + "\n");

            writer.close();

            System.out.println("Bill saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving bill.");
        }

        sc.close();
    }
}
