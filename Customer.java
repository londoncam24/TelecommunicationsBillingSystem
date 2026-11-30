
public class Customer {

    public int customerID;
    public String name;
    public String planType;
    public double monthlyFee;
    public double dataUsage;
    public int callUsage;

    public Customer(int customerID, String name, String planType,
                    double monthlyFee, double dataUsage, int callUsage) {

        this.customerID = customerID;
        this.name = name;
        this.planType = planType;
        this.monthlyFee = monthlyFee;
        this.dataUsage = dataUsage;
        this.callUsage = callUsage;
    }

}
