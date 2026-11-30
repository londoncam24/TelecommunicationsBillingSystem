import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class BillingGUI {

    public void start() throws Exception {

        JOptionPane.showMessageDialog(null,
                "Welcome to the Telecommunications Billing System!");

        File file = new File("CustomerData.txt");

        boolean found = false;

        while (found == false) {

            String customerID = JOptionPane.showInputDialog(
        "Enter Customer ID:");

if (customerID == null) {
    break;
}

if (!customerID.matches("[0-9]+")) {
    JOptionPane.showMessageDialog(null,
            "Invalid Customer ID! Please enter numbers only.");
    continue;
}

            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);

                if (id == Integer.parseInt(customerID)) {

                    found = true;

                    String name = data[1];
                    String plan = data[2];
                    double monthlyFee = Double.parseDouble(data[3]);
                    double dataUsage = Double.parseDouble(data[4]);
                    int callUsage = Integer.parseInt(data[5]);

                    Customer customer = new Customer(id, name, plan,
                            monthlyFee, dataUsage, callUsage);

                    BillingSystem billing = new BillingSystem();

                    billing.calculateBill(customer);

                    PrintWriter output = new PrintWriter(
                            new FileWriter("MonthlyBills.dat", true));

                    output.println("MONTHLY BILL RECEIPT");
                    output.println("Customer ID: " + id);
                    output.println("Name: " + name);
                    output.println("Plan: " + plan);
                    output.println("Monthly Fee: $" + monthlyFee);
                    output.println("Data Usage: " + dataUsage + " GB");
                    output.println("Call Usage: " + callUsage + " minutes");
                    output.println("Extra Data Charge: $" + billing.extraDataCharge);
                    output.println("Extra Call Charge: $" + billing.extraCallCharge);
                    output.println("Total Bill: $" + billing.totalBill);
                    output.println("----------------------------");

                    output.close();

                    String message = "MONTHLY BILL RECEIPT\n\n";
                    message += "Customer ID: " + id + "\n";
                    message += "Name: " + name + "\n";
                    message += "Plan: " + plan + "\n";
                    message += "Monthly Fee: $" + monthlyFee + "\n";
                    message += "Data Usage: " + dataUsage + " GB\n";
                    message += "Call Usage: " + callUsage + " minutes\n\n";
                    message += "Extra Data Charge: $" + billing.extraDataCharge + "\n";
                    message += "Extra Call Charge: $" + billing.extraCallCharge + "\n";
                    message += "----------------------------\n";
                    message += "TOTAL BILL: $" + billing.totalBill;

                    JOptionPane.showMessageDialog(null, message);

                    break;
                }
            }

            input.close();

            if (found == false) {
                JOptionPane.showMessageDialog(null,
                        "Customer ID not found! Please try again.");
            }
        }
    }
}


