//Name: Rania Boateng Akoto |ID:22438775  |Question 3
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    //constructor.
    public HourlyEmployee(String name, String staffId,double hourlyRate, double hoursWorked ){
        super(name, staffId);
        this.hourlyRate= hourlyRate;
        this. hoursWorked= hoursWorked; 
     }

     public double getHoursWorked(){
        return hoursWorked;
     }

     //override
     @Override 
     public double calculatePay(){
        if (hoursWorked <= 160){
            return hoursWorked * hourlyRate;
        }
        double regularPay =160*hourlyRate;
        double overtimePay =(hoursWorked -160)*hourlyRate * 1.5;
        return regularPay + overtimePay;
     }
     @Override 
     public String getRole(){
        return "Hourly";
     }

}
