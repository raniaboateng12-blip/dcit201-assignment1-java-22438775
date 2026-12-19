//Name: Rania Boateng Akoto |ID:22438775  |Question 3
public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    //constructor.
    public Employee(String name, String staffId){
        this.name=name;
        this.staffId = staffId;
        this.monthlySalary =0.0;
    }
    protected void setMonthlySalary(double monthlySalary){
        this.monthlySalary =monthlySalary;
    }
    //getters
    public String getName(){
        return name;
    }
     public String getStaffId(){
        return staffId;
     }
     public double calculatePay(){
        return monthlySalary;
     }
     public String getRole(){
        return "Salaried";
     }

     //override
     @Override
     public String toString(){
        return staffId + " |"+ name+ " | " +getRole()+ " | GHS "+ String.format("%.2f", calculatePay());
     }
    }