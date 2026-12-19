//Name: Rania Boateng Akoto |ID:22438775  |Question 3
public class Payroll {
    public static double totalPayroll(Employee[]staff){
        double sum = 0.0;
        for (Employee person: staff){
            sum += person.calculatePay();
        }
        return sum;
    }

    //overloading
    public static double calculateBonus(Employee e){
        return e.calculatePay()* 0.10;
    }
     public static double calculateBonus(Employee e, double percent){
        return e.calculatePay()* (percent/100.0);
     }
    public static String describe(Employee e){
        if (e instanceof HourlyEmployee hourly){
        return e.getName() + " Worked "+hourly.getHoursWorked() + "hours.";
        }
         if (e instanceof CommissionEmployee commission){
        return e.getName() + " made GHS " + String.format("%.2f", commission.getSalesTotal()) + "in sales.";
         }
         return e.getName()+ " is on a fixed amount of GHS" + String.format("%.2f", e.calculatePay())+ ".";
        }
    }