
public class BillingSystem {

    public double extraDataCharge;
    public double extraCallCharge;
    public double totalBill;

    public void calculateBill(Customer customer) {

        double includedData = 0;
        int includedCalls = 0;

        if (customer.planType.equals("Basic")) {
            includedData = 3;
            includedCalls = 100;
        }
        else if (customer.planType.equals("Standard")) {
            includedData = 8;
            includedCalls = 300;
        }
        else if (customer.planType.equals("Premium")) {
            includedData = 15;
            includedCalls = 600;
        }

        extraDataCharge = 0;
        extraCallCharge = 0;

        if (customer.dataUsage > includedData) {
            extraDataCharge = (customer.dataUsage - includedData) * 5;
        }

        if (customer.callUsage > includedCalls) {
            extraCallCharge = (customer.callUsage - includedCalls) * 0.10;
        }

        totalBill = customer.monthlyFee + extraDataCharge + extraCallCharge;
    }
}
