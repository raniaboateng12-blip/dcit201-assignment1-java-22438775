//Name: Rania Boateng Akoto |ID:22438775  |Question 3
public class CommissionEmployee extends Employee{
    private double salesTotal;
    private double commissionRate;

    //constructors
    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate){
        super(name, staffId);
        setMonthlySalary(baseSalary);
        this.salesTotal= salesTotal;
        this.commissionRate =commissionRate;
    }
    public double getSalesTotal(){
        return salesTotal;
    }
    @Override
    public double calculatePay(){
        double commission = salesTotal * commissionRate;
        return super.calculatePay() + commission;
    }

    //override
    @Override
    public String getRole(){
        return "Commission";
    }
}